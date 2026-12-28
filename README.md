# Iron Lion 4977 - BIOCORE

Este es el repositorio del código de nuestro equipo, Iron Lion 4977, para la temporada 2027 de FRC.

## Antes de trabajar en el código

**Por favor, avísame antes de empezar** (Jesús, [JDHVa](https://github.com/JDHVa)). Así sabemos quién está haciendo qué y no chocamos con los cambios de otra persona.

**Trabaja siempre en tu branch, nunca directo en `main`.** La branch lleva **tu nombre**, no el del cambio, para saber quién trabajó en qué. Si algo sale mal, `main` sigue funcionando.

La primera vez, crea tu branch (cambia `ana` por tu nombre):

```bash
git switch main
git pull
git switch -c ana
git push -u origin ana
```

Cada vez que vayas a trabajar, trae primero lo nuevo de `main`:

```bash
git switch ana
git pull
git merge origin/main
```

Cuando termines:

```bash
git add .
git commit -m "Explica qué cambiaste"
git push
```

Después abre un pull request en GitHub y avísame para revisarlo juntos.

Cada merge a `main` debe ser un cambio grande y llevar su entrada en la [bitácora](docs/bitacora/README.md): qué se hizo, por qué, qué se logró y qué sigue.

En `PENDIENTES.md` está en qué vamos y en `INICIALIZACION.md` cómo preparar tu computadora.
