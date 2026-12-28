# TeleOp goals

What the team wants the robot to achieve in TeleOp, with candidate approaches.

**How to read this file:** `What` is the goal and is what matters. `How` is a starting idea; replace it if a better approach reaches the same goal. This is not an implementation spec: hardware values live in `hardware.md`, verified APIs in `wpilib-2027.md`, and rules in `../AGENTS.md`. The Spanish team version is `word/TeleOp_Iron_Lion_4977_Ideas.docx`.

## Core intent

- The robot knows where it is, automates repetitive precision work and helps the drivers decide better.
- The robot suggests and assists. The operators decide and confirm.
- Assistance is passive and gradual, never abrupt.
- Drivers get information by touch and sight without having to look at the laptop.
- Shared features work on the mecanum chassis first and carry over to the MK5n swerve.

## Localization and driving

### Field pose
- **What:** Know the robot's field position and heading at all times. Most other goals depend on this.
- **How:** Fuse AprilTags from two Limelight 3 cameras, Pigeon 2 heading and wheel odometry on Systemcore, weighting each source by its current confidence.

### Consistent driving
- **What:** The robot moves where the driver pushes the stick, regardless of heading, and feels the same all match.
- **How:** Field-centric control, closed-loop wheel velocity, acceleration limiting and a precision mode. Keep a chassis-independent interface that takes robot velocities, with mecanum and swerve behind it.

## Automatic actions

### Auto-align and place
- **What:** The operator picks a target, the robot aligns precisely, and the operator confirms the release.
- **How:** Use field pose for the approach and AprilTags for the final correction. An 8x8 time-of-flight sensor (VL53L5CX) may help at close range. Runs while the button is held; releasing it returns full control.

### Assisted lane
- **What:** Recognize where the driver is heading and help them get there so gently that it feels like normal driving. Help grows as the destination becomes clearer.
- **How:**
  - Build a straight line, or the best path when that is not suitable, to the predicted target.
  - Track the error between actual motion and the path. Falling error raises confidence; rising error lowers it faster.
  - Scale lateral correction and pre-rotation with confidence, blending into auto-align.
  - Yield immediately when the driver steers away. If the deviation lasts about 1 s, disable the lane for about 10 s.
  - Require a confident pose from a recent AprilTag, not continuous tag visibility.
  - Toggle by holding LS (left stick press), with a distinct vibration for on and off.
  - Implement as one isolated transform of driver input that returns the input unchanged when disabled, so it can be removed easily.

### One-button sequences
- **What:** Request a multi-step action with one button, with mechanisms preparing as the robot nears the zone.
- **How:** Small composed commands with sensor-confirmed transitions, including a check that the piece is held.

## Driver recommendations

### Best scoring route
- **What:** Infer what the driver is trying to do and show the route that saves the most time. While they collect a piece, already have the best scoring route ready.
- **How:** Bayesian intent estimate from motion, joystick and piece possession; path search for candidates; Monte Carlo to compare them under uncertainty. Runs on the laptop.

### Robot prediction
- **What:** Know where nearby robots are and estimate where they will be in 1, 2 and 3 seconds.
- **How:** Detect bumpers and the structure above them on the Orange Pi 5, estimate range from apparent bumper height, and track each robot with a Kalman filter. Express predictions as areas that widen with time. Consider a learned world model once there is data.

### Game piece prediction
- **What:** Know where a rolling or bouncing piece is going and get there first.
- **How:** Camera tracking, velocity estimation and a bounce model fitted to the real piece.

### Defense escape
- **What:** Notice when the robot is being blocked and show the driver the way out.
- **How:** Compare commanded and actual motion, add motor current, and use nearby robot positions to choose the freest side.

### Cycle clock
- **What:** Show at a glance how many more cycles fit in the match.
- **How:** Divide remaining time by recent cycle times. Each lit LED section is one cycle.

### Field memory
- **What:** Remember which scoring locations are used and which are free, and recommend the next one.
- **How:** Record our placements and update the rest from cameras or an operator button.

## Information display

### Clear signals
- **What:** Operators understand the robot without turning to the laptop.
- **How:** Give each channel one job:
  - Vibration: urgent events such as impacts, jams, piece acquired and assistance off.
  - Robot LEDs: robot state, active mode and cycle clock.
  - Arrows: recommended route and escape side.
  - Sound: end-of-match cues.

### X-ray view
- **What:** Let the driver see what is behind a wall or obstacle as if it were not there.
- **How:** A 3D digital twin of the field, driven by our pose and detected robots and pieces. Show it on the laptop, a portable monitor or the Quest.

### Meta Quest 3S
- **What:** The driver sees the real field from their own viewpoint, with arrows, X-ray and signals on top, plus an optional small view from the robot's front camera.
- **How:** A native app that renders on the headset and needs no controllers. Receive only compact robot state over a wired link, and align to the field with AprilTags.

## Learning and practice

### Ghost driver
- **What:** Replay a match in 3D beside a ghost showing decisions that could have been better, such as another piece or route.
- **How:** Replay AdvantageKit logs, simulate alternatives and compare each cycle with the team's best.

### Learning from recommendations
- **What:** Routes and suggestions improve with use.
- **How:** Log each suggestion, the driver's action and the resulting time. Tune the time estimates first, then consider training a model.

### Driver training
- **What:** The driver practices a lot and arrives used to the assistance.
- **How:** MoSim for general skill, the team's WPILib simulation for practice with assistance, and Quest routes over a real floor.

## Reliability

### Pre-match check
- **What:** Know quickly whether the robot is ready.
- **How:** A routine covering motors, sensors, cameras, battery and communication, complemented by `ironhealth` log analysis.

### Degraded mode
- **What:** One failure does not take out the whole robot, and operators know which function was lost.
- **How:** Disable only the affected features, keep manual driving and show the state on the LEDs.

### Complete logging
- **What:** Be able to understand any moment of a match afterwards.
- **How:** Record sensors, motors, driver input and decisions with AdvantageKit so matches can be replayed.

## Where things run

- **Systemcore:** driving, pose, alignment, sequences, safety and logging.
- **Orange Pi 5:** robot and game piece detection.
- **Raspberry Pi 5:** optional support for cameras and distance sensors.
- **Laptop:** intent, routes, prediction, Monte Carlo and the 3D twin.
- **Meta Quest 3S:** driver visualization.
