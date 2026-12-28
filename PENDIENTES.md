# Pendientes

Estado al 26 de diciembre de 2026. Cubre el robot (`C:\Users\jesus\Yo\IronLion`) y el analizador (`D:\Yo\Proyectos\IronLion\ironhealth`). **No hay commits en ninguno de los dos.**

## Por aquí seguimos

1. **Repetir la segunda revisión de ironhealth.** Se detuvo a medias y no dejó resultados. Debe intentar romper los 15 arreglos de `ironhealth\docs\specs\03-review-corrections.md` con casos distintos y buscar errores nuevos.
2. **Corregir** lo que encuentre.
3. **Primer commit local de los dos repos.** Falta que lo autorices. En IronLion hay que quitar del índice los archivos viejos de 2026. En ironhealth, decidir si se incluye `Diagnóstico Automático FRC 2027.docx`.

## ironhealth

Hecho: lee los 31 logs públicos, pasan 141 pruebas y los errores graves que se repitieron ya no ocurren. **Todavía no sirve para decidir si un robot está sano.**

Los números de la última validación los midió Sonnet; falta repetirlos.

- [ ] Una pérdida de velocidad de 20 % no se detecta.
- [ ] Revisar el mínimo de 2 A para avisar cambios de corriente: bajó de 26 % a 12 % la detección de +25 % de corriente en el 6324.
- [ ] Decidir el mínimo de ruido de corriente. Propuesta sin aplicar: exigir también `(valor - referencia) x corriente en crucero > 0.5 A`.
- [ ] Un nombre mal codificado a la mitad de un log descarta todo lo que sigue. El reporte lo marca como truncado.
- [ ] `no_response` y `never_connected` solo se han probado con datos simulados.
- [ ] Probar con un `.wpilogxz` real de AdvantageKit 2027.

Después:

- [ ] Rutina segura: mover cada mecanismo igual y a velocidad constante para comparar mejor.
- [ ] Descarga automática de logs al conectar la laptop al robot.
- [ ] Librería para el robot, para que la usen otros equipos.
- [ ] Leer `.revlog` y `.hoot`.
- [ ] Que `frc-stats` lea el formato nuevo (`format_version` 2).
- [ ] Alertas en vivo sencillas.

## Robot

Hecho: plantilla Beta 1 con AdvantageKit, REVLib y Phoenix 6. Compila y pasan sus 2 pruebas. Sonnet reportó que la simulación grabó un log y lo repitió.

- [ ] Instalar WPILib 2027 en la laptop.
- [ ] Llenar `docs\hardware.md`: bus e ID de la PDH, IMU, motores y controladores.
- [ ] Confirmar el chasis: swerve o mecanum.
- [ ] Registrar los canales de la PDH cuando se sepa su bus e ID.
- [ ] En el robot: grabación en USB, NT4 y tiempo de ciclo con los logs activos.
- [ ] PathPlanner, Choreo y PhotonVision: revisar si ya tienen versión para Beta 1.
- [ ] `Instalacion_Software_FRC_2027.docx` todavía dice alpha-7.

## Para después

- **IronScout:** usar logs de equipos aliados para mejorar la IA, solo con las trayectorias.
- **Simulación 3D:** demo del chasis siguiendo rutas en AdvantageScope.

## Archivos temporales

Los logs públicos y los scripts de revisión están en `C:\Users\jesus\AppData\Local\Temp\claude\s\408499605685\scratchpad` y se pueden borrar solos. Los logs se vuelven a bajar de los repositorios listados en `ironhealth\docs\validation.md`. No se deben subir a ningún repo.
