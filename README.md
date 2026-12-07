# Kata 1 - IntelliJ IDEA y Git

Ingeniería de Software 2 (ULPGC)

Vídeo: https://youtu.be/drymiFqi5Gs

## Objetivo

Practicar lo básico del IDE (crear un proyecto, ejecutar, depurar, refactorizar) y el flujo de
Git con `master` y `develop`. El programa es pequeño: una clase `Person` que calcula la edad a
partir de la fecha de nacimiento.

## Cómo ejecutarlo

Requisitos: JDK 21 y Maven. No tiene dependencias externas.

Desde IntelliJ se abre la carpeta, se comprueba que el SDK es el 21 y se ejecuta `Main` con
`Shift+F10`. Desde la terminal:

```bash
javac -d out src/main/java/software/ulpgc/*.java
java -cp out software.ulpgc.Main
```

Salida (depende de la fecha actual):

```
Romina tiene 20 años
```

## Clases

- `Person`: record con `name` y `birthday`. El método `age()` usa
  `Period.between(birthday, LocalDate.now())` para calcular los años cumplidos.
- `Main`: crea una persona y muestra su edad por consola.

## Repeticiones

Cada repetición está en su rama (`develop-rep1`, `develop-rep2`, `develop-rep3`). Al terminar
cada una hice merge en `develop` y luego en `master`.

1. Clase `Person` con constructor y getters a mano, y la edad calculada como días / 365 (~55 min).
2. Rehecha desde cero, cambiando el cálculo a `Period.between`, porque dividir entre 365 falla
   con los bisiestos (~20 min).
3. Rehecha otra vez, convirtiendo `Person` en un `record` (~10 min).

## Comprobaciones

- Ejecutado desde IntelliJ y desde la terminal.
- Breakpoint en el constructor del record y en `age()`, usando Evaluate Expression (`Alt+F8`)
  para ver el `Period`.
- Renombrado un método con `Shift+F6`.
- Clonado el repo en otra carpeta y ejecutado de nuevo para ver que no depende de nada local.

Casos probados a mano (con fecha 2026-12-02):

| Nacimiento | Edad |
|------------|------|
| 2006-12-02 (cumple hoy) | 20 |
| 2006-12-03 (cumple mañana) | 19 |
| 2004-02-29 | 22 |
| 2027-12-02 (fecha futura) | -1 |

La fecha futura no se valida, así que da una edad negativa.
