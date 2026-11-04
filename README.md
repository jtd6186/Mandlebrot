# Mandelbrot Set Explorer

An interactive Mandelbrot set viewer in Java. Pan around the fractal and zoom in to explore its detail.

![Full Mandelbrot set](docs/overview.png)

## How it works

- **Escape-time algorithm:** each pixel maps to a point `c` on the complex plane. The program iterates `z = z^2 + c` from zero and counts the steps until `|z|` exceeds 2. Points that never escape are in the set and drawn black.
- **Adaptive detail:** the iteration limit grows as you zoom in, so deep zooms keep their detail.
- **Smooth coloring:** the escape count goes through shifted cosine waves for red, green and blue, which gives a continuous rainbow gradient.
- **Rendering:** pixels are written directly into a `BufferedImage`, then drawn to the window in one call.

![Deep zoom into the boundary](docs/deep.png)

## Controls

| Key | Action |
| --- | --- |
| W / A / S / D | Pan up / left / down / right |
| - | Zoom in |
| = | Zoom out |
| R | Reset the view |

## Run it

Requires a Java JDK (8 or newer). From the repository root:

```
javac -d out src/*.java
java -cp out Main
```
