# Inicialización

Guía para que un agente (Claude Code, Antigravity u otro) revise que una computadora tenga todo lo necesario para trabajar en este repositorio.

**Cómo usarla:** abre el proyecto y escribe: `Sigue INICIALIZACION.md y dime qué falta`.

## Reglas para el agente

- Primero revisa todo, sin instalar nada. Después muestra qué falta y pregunta antes de instalar.
- No actualices versiones ni cambies código para que algo funcione.
- No ejecutes `deploy`, no instales firmware y no habilites un robot.
- Si algo falla, muestra el error exacto. No digas que está listo sin haberlo comprobado.

## 1. Repositorio

```powershell
git --version
git status -sb
git pull --ff-only
```

Si hay cambios locales que lo impidan, no los borres: avisa.

## 2. WPILib 2027 y Java 25

```powershell
Test-Path C:\Users\Public\wpilib\2027
& C:\Users\Public\wpilib\2027\jdk\25\bin\java.exe -version
```

La versión de WPILib debe coincidir con la de `GradleRIO` en `build.gradle`. Si falta, se instala desde la [página oficial de versiones](https://github.com/wpilibsuite/allwpilib/releases). En Mac o Linux la carpeta es distinta.

## 3. Vendordeps

Deben existir estos archivos en `vendordeps/`:

- `AdvantageKit.json`
- `AprilTag.json`
- `CommandsV2.json`
- `Phoenix6-frc2027.1-1-beta-1.json`
- `REVLib.json`

Cada uno debe tener `"wpilibVersion": "2027.1-1"`. LimelightLib 2 ya viene incluida en WPILib: **no la agregues aparte**. Si falta un archivo, recupéralo con git; no bajes otra versión.

## 4. Descargar dependencias y compilar

La primera vez necesita internet.

```powershell
$env:JAVA_HOME = "C:\Users\Public\wpilib\2027\jdk\25"
.\gradlew dependencies --configuration compileClasspath
.\gradlew build
```

No debe aparecer `FAILED` y debe terminar en `BUILD SUCCESSFUL`. `build` también corre las pruebas.

## 5. Programas para trabajar con el robot

No hacen falta para compilar. Revisa cuáles están instalados y repórtalos como opcionales:

- FIRST Driver Station 2027
- AdvantageScope, incluido con WPILib
- REV Hardware Client, para los Spark Max
- Phoenix Tuner X, para el Pigeon 2 y otros dispositivos CTRE
- Limelight Hardware Manager, para las Limelight y la Systemcore

## Reporte final

```
Repositorio: listo | falta ...
WPILib y Java: listo | falta ...
Vendordeps: listo | falta ...
Compilación y pruebas: listo | error exacto
Programas opcionales que faltan: ...
Siguiente paso: ...
```

Si todo está listo, lee `PENDIENTES.md` para saber en qué va el equipo.
