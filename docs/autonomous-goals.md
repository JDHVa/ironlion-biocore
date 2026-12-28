# Autonomous goals

What the team wants the robot to achieve in autonomous, with candidate approaches.

**How to read this file:** `What` is the goal and is what matters. `How` is a starting idea; replace it if a better approach reaches the same goal. Everything will be revisited once the game is known. This is not an implementation spec: hardware values live in `hardware.md`, verified APIs in `wpilib-2027.md`, rules in `../AGENTS.md`, and shared TeleOp features in `teleop-goals.md`. The Spanish team version is `word/Autonomo_Iron_Lion_4977_Ideas.docx`.

## Core intent

- The robot makes its own decisions. Nobody confirms actions in autonomous.
- There is an ideal route, and a good answer when reality departs from it.
- Priority in qualification: ranking point, then points, then a good TeleOp starting position.
- Priority in playoffs: points, then a good TeleOp starting position.
- If the game has no autonomous ranking point, maximize points and progress toward the ranking points that exist.
- Everything needed to decide during autonomous is on the robot.

## Decision making

### Ideal route with branches
- **What:** Follow a main route where everything goes well and find the best way to continue when something changes.
- **How:** Model it as a decision graph. The team describes it as a tree whose branches try to return to the main one; identical situations merge into one node, which keeps it small. From any state choose the best continuation, which is often, but not always, rejoining the main route. Outreach analogy: a GPS that recalculates.

### Decision table
- **What:** Always know the best next action without planning from scratch.
- **How:**
  - Compute a policy offline on the laptop, for example with dynamic programming.
  - Candidate state: field zone, time left, held pieces, remaining pieces, robot health, battery level and nearby robots.
  - Candidate actions: collect, score, wait, reroute, recover, go to the TeleOp start.
  - Look up by discretized state several times per second, with hysteresis so the robot does not flip between plans.
  - The table picks the action; a path planner and controller execute it.
  - Built at the shop and stored on the robot. Before a match, only the start, mode and alliance information are selected.

### Objective switch
- **What:** Secure the ranking point first in qualification; maximize points in playoffs.
- **How:** Same system with a different objective and table. It is independent of start position and alliance mode, not a separate route.

### Time awareness
- **What:** Know the time left and decide what still fits. Change plan if a piece takes too long.
- **How:** Internal clock plus measured duration distributions per action.

## Starts and routes

### Three ambitious starts
- **What:** Start from three positions and aim for the best result from each.
- **How:** One decision system, three initial states. The laptop only selects start and mode.

### Alliance mode
- **What:** Adapt to what the other robots do and benefit from their routes without getting in the way.
- **How:** Agree on routes before the match and detect robots with YOLO on the Orange Pi 5. Waiting is an action in the table, taken only while it is worth it. If detection is unavailable, use the agreed timing.

### Basic routine
- **What:** Always have a simple and very reliable option.
- **How:** A short fixed routine that depends on as few systems as possible, also used as the fallback.

## Starting well and recovering

### Guided placement
- **What:** Make it easy to place the robot at the right position and angle.
- **How:** While disabled, read AprilTags and use the robot LEDs to show whether it is placed correctly or which way to move it.

### Initial correction
- **What:** Join the route even if placement was not perfect.
- **How:** Take the actual starting pose from AprilTags and adjust the first segment.

### Recovery
- **What:** Reorganize and continue after a collision, a missed piece or a failure.
- **How:** Stop, find an AprilTag, confirm pose and pick the best branch from there. With a failed motor, switch to a slower drive mode with simpler goals.

### Action confirmation
- **What:** Know whether a piece was really collected or placed before moving on.
- **How:** Combine sensors, camera and motor current.

## Simulation and improvement

### Thousands of simulated matches
- **What:** Find mistakes on the computer before they happen on the field.
- **How:** Fast headless Monte Carlo with varied battery voltage, current, collisions, missed pieces, camera loss, pose error and motor failures. Use the results to improve the table, and calibrate the model with real logs.

### 3D review
- **What:** See how autonomous behaves and understand each decision.
- **How:** Replay the failed cases in 3D with the ideal route, the route taken and the alternatives.

### Learning from real matches
- **What:** Each match improves the next.
- **How:** Compare plan and reality from AdvantageKit logs, then update durations and success probabilities.

### Explaining it in the pit
- **What:** Anyone can understand how the robot thinks.
- **How:** Show the decision tree beside the 3D simulation, using the GPS analogy.

## Helping other teams

### Alliance USB kit
- **What:** Teams without an autonomous can at least move and help the alliance. It is also a Gracious Professionalism project.
- **How:** A USB drive with the Claude Code installer, `AGENTS.md`, `CLAUDE.md` and tested simple templates for tank, mecanum and swerve. Sign in on the spot; no credentials are stored on the drive.

### Understanding their robot
- **What:** Code written together is correct for their robot and fits our route.
- **How:** Create a `context.md` with them covering drivetrain, motors, controllers, IDs, inversions, language, current code and starting position, plus our autonomous plan.

### Keeping their version safe
- **What:** They can always return to the code they had.
- **How:** Save their version, work on a new branch, review changes with them, test with wheels off the ground first and then move slowly on the floor. Their team deploys it.

## Where things run

- **Laptop:** table generation, Monte Carlo, 3D review and pre-match selection.
- **Systemcore:** decision table, pose, path following, mechanisms, safety and logging.
- **Limelight 3 (x2):** AprilTags.
- **Orange Pi 5:** robot and game piece detection.

## Code

Written as code rather than built in a graphical route editor. Reuses pose, auto-align, sequences and route planning from TeleOp, and works on mecanum first, then swerve.
