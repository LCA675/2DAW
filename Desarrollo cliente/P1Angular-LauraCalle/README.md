# Robots ⚔️ Dragones

Práctica 1 de Angular de Laura Calle Anguita (2º DAW).

Es un marcador de un partido entre los robots y los dragones. Cada equipo tiene un botón para sumarle un punto y el marcador te dice quién va ganando o si van empate. También hay un botón para reiniciar el marcador a 0.

## Qué he usado

- **Signals** para guardar los puntos de cada equipo, así Angular sabe cuándo cambian y actualiza la pantalla.
- **@if / @else if** para enseñar el mensaje de empate o de quién va ganando.
- **(click)** en los botones para llamar a las funciones que suman o reinician los puntos.

## Cómo arrancarlo

```bash
npm install
npm start
```

Y luego abres http://localhost:4200/
