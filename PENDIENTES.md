# En qué vamos

Aquí el equipo ve qué está hecho, qué sigue y qué falta decidir. **Si vas a trabajar en algo, revisa primero este archivo.**

Última actualización: 28 de diciembre de 2026.

## Cómo usarlo

- Antes de empezar, avísale a Jesús y pon tu nombre junto a la tarea: `- [ ] Tarea (Ana)`.
- Cuando termines, márcala con `[x]` en tu branch, junto con tu cambio.
- Si descubres algo pendiente, agrégalo aquí.
- Si es tu primera vez en el proyecto, empieza por `INICIALIZACION.md`.

## Lo que sigue

- [ ] Llenar `docs/hardware.md` con lo que ya está confirmado del robot.
- [ ] Revisar las ideas de TeleOp y autónomo cuando se conozca el juego, y decidir qué se hace primero.
- [ ] Preparar el chasis mecanum para las primeras pruebas.

## Hecho

- [x] Proyecto base con WPILib 2027 Beta 1, AdvantageKit, REVLib y Phoenix 6. Compila y pasan sus pruebas.
- [x] WPILib 2027 instalado en la laptop de Jesús.
- [x] Repositorio en GitHub.
- [x] Ideas de TeleOp: `docs/word/TeleOp_Iron_Lion_4977_Ideas.docx` y `docs/teleop-goals.md`.
- [x] Ideas de autónomo: `docs/word/Autonomo_Iron_Lion_4977_Ideas.docx` y `docs/autonomous-goals.md`.

## Por confirmar

- [ ] Swerve MK5n: el fabricante sólo lista el Kraken X44 para la dirección. Confirmar existencia y entrega antes de comprar.
- [ ] Encoders para la swerve: no vienen incluidos.
- [ ] Cuántos NEO V1.1 y Spark Max quedan libres sin desarmar el mecanum.
- [ ] Modelo exacto de las Limelight 3 y si ya tienen versión 2027.
- [ ] Tipo de tira LED de 12 V: si se puede controlar por secciones.
- [ ] Modelo y memoria de la Orange Pi 5.
- [ ] Bus e ID de CAN de la PDH, y sus canales.

## Robot

- [ ] Probar en el robot: grabación en USB, NT4 y tiempo de ciclo con los logs activos.
- [ ] Probar la IMU, las Limelight y la posición con AprilTags.
- [ ] PathPlanner, Choreo y PhotonVision: agregarlos sólo si hacen falta y ya tienen versión para Beta 1.
- [ ] Revisar que `Instalacion_Software_FRC_2027.docx` ya no diga alpha-7.

## ironhealth

Es el analizador de logs y vive en otro proyecto. **Todavía no sirve para decidir si un robot está sano.** Lee los 31 logs públicos y, según el último reporte, pasan sus 141 pruebas.

Ahora:

- [ ] Repetir la segunda revisión, que se detuvo a medias, y corregir lo que encuentre.
- [ ] Hacer su primer commit y decidir si incluye `Diagnóstico Automático FRC 2027.docx`.
- [ ] Repetir los números de la última validación.

Problemas conocidos:

- [ ] Una pérdida de velocidad de 20 % no se detecta.
- [ ] Revisar el mínimo de 2 A para avisar cambios de corriente: bajó de 26 % a 12 % la detección de +25 % de corriente en el 6324.
- [ ] Decidir el mínimo de ruido de corriente. Propuesta sin aplicar: exigir también `(valor - referencia) x corriente en crucero > 0.5 A`.
- [ ] Un nombre mal codificado a la mitad de un log descarta todo lo que sigue. El reporte lo marca como truncado.
- [ ] `no_response` y `never_connected` sólo se han probado con datos simulados.
- [ ] Probar con un `.wpilogxz` real de AdvantageKit 2027.

Después:

- [ ] Rutina segura: mover cada mecanismo igual y a velocidad constante para comparar mejor.
- [ ] Descarga automática de logs al conectar la laptop al robot.
- [ ] Librería para el robot, para que la usen otros equipos.
- [ ] Leer `.revlog` y `.hoot`.
- [ ] Que `frc-stats` lea el formato nuevo (`format_version` 2).
- [ ] Alertas en vivo sencillas.

Los logs públicos no se suben a ningún repo; se vuelven a bajar con la lista de `docs/validation.md` de ironhealth.

## Para después

- **IronScout:** usar logs de equipos aliados para mejorar la IA, sólo con las trayectorias.
- **Simulación 3D:** demo del chasis siguiendo rutas en AdvantageScope.
