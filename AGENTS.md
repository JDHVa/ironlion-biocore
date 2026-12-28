# Iron Lion 4977: robot code 2027

Competition code for a real FRC robot. A mistake can injure someone, break a mechanism or lose a match. When speed and certainty conflict, choose certainty.

- **Platform:** Systemcore, Java 25, WPILib `2027.1-1.0-beta`, Commands v2, AdvantageKit `27.0.0-beta-1`, REVLib and Phoenix 6 for 2027.
- **Package:** `first.robot`. Entry point: `first.Main`.
- **Read before coding:** `docs/wpilib-2027.md` (API changes) and `docs/hardware.md` (IDs, ports, limits).
- **Audience:** two experienced programmers. Skip beginner explanations and use advanced patterns when they earn their place.

## 1. Ask, never assume

Keep asking until nothing that affects the result is open. Before writing code, list what is unknown and ask about it, grouped, each with a recommendation.

Always ask when any of these is missing or contradictory:

- CAN IDs, buses, ports, PDH channels, inversions, gear ratios, dimensions
- Motor and controller models, current limits, travel limits, homing method
- What a mechanism must do, and what it must do when a sensor or device fails
- Button bindings and driver preferences
- Game rules that affect the design

Never fill a gap with a plausible value, not even as a temporary one. Do not ask what the repository or the official docs already answer: look it up.

## 2. Only 2027 APIs, always verified

Model training data is mostly 2026 and earlier, so what you remember is probably wrong here.

- Before using a WPILib or vendor API for the first time in a task, confirm the class, the signature and the units. Sources, in order: the resolved jar (`javap`) or its source at the version in use, the 2027 vendor docs, `https://docs.wpilib.org/en/latest/`.
- Forum posts, blogs, summaries and memory are leads, not evidence.
- `edu.wpi.first`, `frc.robot`, roboRIO and a CAN device built without a bus are signs of old code. Do not write them.
- Compiling is not enough: some changes are silent. See `docs/wpilib-2027.md`.
- If you cannot verify it, say so and do not write it.
- When a WPILib or vendor version changes, recheck `docs/wpilib-2027.md` and update it.

## 3. Your own judgment

- Another agent's report is a claim. Check the decisive parts against the code, the jar or a real run before relying on them.
- The same goes for the user's technical claims and for these files. If the evidence disagrees, say so, show it and propose an alternative.
- Do not agree in order to please, and do not object without evidence.
- Separate what you verified, what you infer and what you do not know.

## 4. Safety

- Nothing moves on enable without a driver or autonomous command.
- Every motor has explicit current limits and a chosen neutral mode, both set in code.
- Every mechanism with limited travel has software limits, and does not run closed-loop until it is homed or has an absolute position.
- Every command that moves something defines how it ends and leaves the output safe when interrupted.
- Decide what happens when a sensor disconnects or a value is stale, NaN or out of range. The default is to stop that mechanism and raise an `Alert`.
- Check the status returned by each device configuration. Retry a bounded number of times, then raise an `Alert`.
- Never weaken a limit, interlock or alert to make something work. Ask.
- **Never run `deploy`, flash firmware or enable a robot unless the user asks for it in that moment.**

## 5. Architecture

- One subsystem per mechanism. It alone owns its hardware, and exposes commands and `Trigger`s, never motors.
- Keep hardware access behind an AdvantageKit IO interface for each subsystem: `Intake`, `IntakeIO`, `IntakeIOSparkMax`, `IntakeIOSim`.
- Subsystem logic reads only from its `@AutoLog` inputs, updated once per cycle with `io.updateInputs(inputs)` and `Logger.processInputs(...)`. Reading a device, the clock of another API, a random number or a file directly breaks replay.
- `Logger` is configured first in the `Robot` constructor, before any subsystem exists.
- Compose behavior from small commands. Every command that uses a subsystem requires it.
- The main loop is 20 ms. No `Thread.sleep`, `Timer.delay`, blocking CAN calls or unbounded loops after startup, and avoid allocating every cycle.
- Run fast closed-loop control on the motor controller, not in the main loop.
- Use the units library in public APIs and configuration. A raw `double` carries its unit in the name: `heightMeters`.
- IDs and physical constants live in one place in code and match `docs/hardware.md`.
- Make the smallest change that meets the request. No speculative abstractions.

The drivetrain is undecided, probably swerve and possibly mecanum. Do not write drivetrain code or tie other code to one type until the user confirms.

## 6. Logging

- AdvantageKit records inputs and outputs. Use `Logger.recordOutput` for calculated values, and do not start `DataLogManager`.
- Always log the estimated robot pose as `Pose2d` and the active path target.
- Log every actuator's applied output, current, temperature, velocity, position, setpoint and faults.
- Log battery voltage, PDH channel currents, CAN status and loop time.
- Name signals `Subsystem/Device/QuantityUnit`, for example `Intake/Roller/StatorCurrentAmps`. Keep names stable: comparing matches depends on them.
- Analysis belongs to `ironhealth` and display to `frc-stats`. Do not build either here.

## 7. Comments

- Allowed: identifying a motor or device, or recording a fact the code cannot show, such as where a number came from or a hardware quirk.
- At most two lines. Never describe what the code does.
- No commented-out code, no `TODO`s, no Javadoc that repeats the name.
- Untouched WPILib template files are exempt until they are edited.

```java
// Left elevator motor. Top hard stop measured at 1.32 m.
private final TalonFX leftMotor;
```

Code and identifiers are in English. Team documentation is in Spanish.

## 8. Roles

| Role | Model | Does | Never does |
|---|---|---|---|
| Orchestrator | Opus 5.6 | Asks, researches, writes the spec, delegates, verifies | Write feature code beyond one or two lines |
| `coder` | Sonnet 5.6 | Implements the spec and its tests | Guess hardware or APIs, widen the scope |
| `reviewer` | Opus 5.6 | Tries to prove the diff wrong | Edit files |
| `installer` | Haiku 5.5 | Vendordeps, tools, builds | Edit source, deploy |

If your tool has no subagents, do each role yourself in the same order.

1. **Clarify.** Resolve the open questions with the user.
2. **Spec.** State behavior, files, hardware rows, failure behavior and acceptance checks.
3. **Code.** Run `coder` agents in parallel only when they touch different files.
4. **Review.** Send blocking findings back to `coder`. After three rounds without a clean review, stop and ask the user.
5. **Verify.** The orchestrator reads the diff and runs the checks itself.

### What every delegation prompt contains

Agents start without this conversation. Include:

- **Goal:** the result and why it matters
- **Context:** absolute paths, versions, relevant files and exact rows from `docs/hardware.md`
- **Verified APIs:** the signatures already confirmed, and where
- **Decisions:** what the user chose, and what was ruled out
- **Scope:** files that may change and files that may not
- **Failure behavior:** what must happen when hardware or sensors fail
- **Done when:** checks that can be run or observed
- **Unknowns:** what to report back instead of guessing

## 9. Checks

```powershell
.\gradlew build
.\gradlew test
.\gradlew run
```

- Gradle needs `JAVA_HOME` set to a Java 25 JDK. WPILib 2027 installs one at `C:\Users\Public\wpilib\2027\jdk\25`.
- `run` starts the simulation, opens windows and keeps running. Stop it when you finish.
- Test logic that can be tested without hardware: state machines, conversions, limits, failure paths.
- Simulation does not prove that the real robot works. Say which checks still need the robot.

## 10. Competition mode

When the user says they are at an event:

- Fix only the reported problem, with the smallest reversible change. No refactors or version updates.
- State the risk and how to go back before changing anything.
- Diagnose from logs before editing code: many failures are mechanical or electrical.

## 11. Git

- Work on a branch named after the person, for example `jesus`, never after the change. Do not commit directly on `main`.
- Merge into `main` only when the user asks. Never force-push or rewrite pushed history unless the user asks.
- Never commit secrets, logs or build output.

### Automatic commits and pushes

- Commit without being asked when a significant piece of work is finished: a new feature, subsystem or command, a relevant fix, or another medium or large change.
- Do not commit small edits on their own, such as renaming a motor, adjusting a constant or fixing a typo. Leave them for the next significant commit.
- Before committing, the build and tests must pass if code changed. Include only files from that work, never unrelated changes that were already there. If on `main`, switch to the person's branch first.
- Use a clear message that says what was added or changed.
- Right after the commit, push it to the person's own branch, so the work is not lost if the laptop fails. Never push to `main` or to another person's branch this way.
- If the push fails, keep the commit and explain why. Never force it.
- Always tell the user, once and briefly: what was committed, that it was pushed and to which branch, and that they can keep it, undo it or make it bigger. If they do not answer, keep working and do not bring it up again until they do.
- **Undo:** use `git revert` and push. If the user wants to keep working on the change, leave it in the files uncommitted. If the commit was never pushed, `git reset --soft HEAD~1` is enough.
- **Make it bigger:** add another commit when the extra work is done.

### Merges and the programming log

- Every merge into `main` is a significant change to the robot. If the user asks to merge something small, say so and suggest joining it with more work; if they still want it, do it without a log entry.
- Before merging, bring in `origin/main`, then add the entry to `docs/bitacora/` on the person's branch, so the change and its documentation reach `main` together.
- Use `docs/bitacora/PLANTILLA.md`, one page per day (`YYYY-MM-DD.md`), and add a linked row to the index in `docs/bitacora/README.md`. Several changes on one day share the page. Remove the "no entries yet" line with the first entry.
- Write it in Spanish, in plain words: what was done, why, what was achieved, how it was tested and what comes next. Read the diff and commits instead of relying on memory, and ask the user for the reason if it is not clear.
- Never invent results or fill a day without real work. State what was not tested.
- Changes only to documentation or agent rules do not need an entry.
- This is the team's documentation. The local `bitacoras/` folder is different: it only helps an agent resume a conversation.

## Done means

The behavior matches the spec, the build and tests pass, the review is clean, the hardware values match `docs/hardware.md`, and everything not tested is stated plainly.
