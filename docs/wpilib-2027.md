# WPILib 2027: lo que cambió

Verificado el 25 de diciembre de 2026 contra el código fuente de WPILib `2027.1-1.0-beta` y los jars de REVLib `2027.0.0-beta-1` y Phoenix 6 `27.0.0-beta-1`. Es beta: hay que revisarlo otra vez al cambiar de versión.

## Cambios silenciosos

Compilan o parecen correctos, pero cambian el resultado.

| Tema | En 2027 |
|---|---|
| Origen de la cancha | Está en el **centro**, con +X hacia la alianza **azul** (según las notas de Beta 1) |
| `RobotController.getTime()` | Devuelve **nanosegundos**, no microsegundos |
| `Rotation2d.getRadians()` y `getDegrees()` | Devuelven el ángulo **envuelto** en ±180° |

## Nombres

| 2026 | 2027 |
|---|---|
| `edu.wpi.first.*` | `org.wpilib.*` |
| `edu.wpi.first.wpilibj2.command` | `org.wpilib.command2` |
| `autonomousInit()`, `teleopInit()`, `disabledInit()` | `autonomousStart()`, `teleopStart()`, `disabledStart()` |
| `autonomousExit()`, `teleopExit()`, `disabledExit()` | `autonomousEnd()`, `teleopEnd()`, `disabledEnd()` |
| `robotInit()` | Constructor de `Robot` |
| Modo Test (`testInit()`) | Modo Utility (`utilityStart()`) |
| `motor.set(x)` | `motor.setThrottle(x)` |
| `Encoder` | `QuadratureEncoder` |
| `ChassisSpeeds` | `ChassisVelocities` |
| `SwerveModuleState` | `SwerveModuleVelocity` |
| `SmartDashboard.putNumber()` | `Telemetry.log()` |
| `SendableChooser` | `Selectable`, publicado con `Tunables` |
| `DriverStation.isEnabled()` | `RobotState.isEnabled()` |
| Botones A, B, X, Y | `CommandGamepad`: `faceDown()`, `faceRight()`, `faceLeft()`, `faceUp()` |

- `Translation2d.getAngle()` ahora devuelve `Optional<Rotation2d>`.
- `MotorController` **no** tiene `disable()` ni `stopMotor()` en Beta 1, aunque algunas guías mencionen `disable()`. Los SPARK sí tienen su propio `stopMotor()`, según REV.
- No existen `Servo`, `Counter`, `SmartDashboard` ni `SendableChooser`.

## CAN: el bus es obligatorio

```java
new SparkMax(CANPort.CAN_S0, id, MotorType.kBrushless);
new TalonFX(id, new CANBus(CANPort.CAN_S2));
new PowerDistribution(CANPort.CAN_S0);
```

El orden cambia: REV recibe primero el bus y CTRE recibe primero el ID. Los buses de este ejemplo no son los del robot: ver `hardware.md`.

`PowerDistribution(CANPort)` detecta sola si es CTRE o REV, con el ID por defecto: 0 en CTRE y 1 en REV.

## Logs

| Fuente | Cómo se registra |
|---|---|
| WPILib | `DataLogManager.start()`: USB en `logs`, o `/home/systemcore/logs` |
| REV | `StatusLogger`, activo solo; carpeta con `setLogDirectory()` |
| CTRE | `SignalLogger`; carpeta con `setPath()`, alertas con `enableAlertLogging()` |

## AdvantageKit

Verificado en el jar `27.0.0-beta-1`:

- `Robot` hereda de `LoggedRobot`.
- `WPILOGWriter()` graba en la USB, comprimido como `.wpilogxz`. `withNoCompression()` lo deja en `.wpilog`.
- `Logger.setVendorLogDirectory(...)` junta los logs de REV y CTRE.
- En `build.gradle` están el procesador de `@AutoLog` y la tarea `replayWatch`.

## Fuentes

- [Cambios de WPILib 2027](https://docs.wpilib.org/en/latest/docs/yearly-overview/yearly-changelog.html)
- [Notas de Beta 1](https://github.com/wpilibsuite/allwpilib/releases/tag/v2027.1-1.0-beta)
- [Compatibilidad de librerías y Systemcore](https://github.com/wpilibsuite/SystemcoreTesting)
- [Changelog de Phoenix 6](https://api.ctr-electronics.com/changelog)
- [Ejemplos de Phoenix 6 para Beta 1](https://github.com/CrossTheRoadElec/Phoenix6-Examples/tree/2027_beta1)
