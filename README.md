# Kata 1 · Familiarización con IntelliJ IDEA y flujo Git

Ingeniería de Software 2 · Escuela de Ingeniería Informática (ULPGC)

## Vídeo explicativo

**Vídeo (máx. 7 min):** [https://youtu.be/drymiFqi5Gs](https://youtu.be/drymiFqi5Gs)

## Objetivo

El objetivo de esta kata no es resolver un problema complejo, sino automatizar el uso
cotidiano del entorno de desarrollo: crear un proyecto Java en IntelliJ IDEA, ejecutarlo,
navegar por el código, depurarlo, refactorizarlo y trabajar con un flujo Git/GitHub
básico (`master`, `develop`, commits, merge y push).

El microproyecto se ha repetido **tres veces** con el mismo alcance para ganar soltura.

## Requisitos

| Elemento | Versión |
|----------|---------|
| JDK | 21 |
| Herramienta de construcción | Maven (`pom.xml`) |
| IDE | IntelliJ IDEA |
| Dependencias externas | Ninguna (solo la librería estándar de Java: `java.time`) |

## Cómo compilar y ejecutar

### Desde IntelliJ IDEA
1. Abrir la carpeta del proyecto (IntelliJ lo detecta como proyecto Maven).
2. Comprobar que el SDK del proyecto es JDK 21 (*File → Project Structure → Project*).
3. Abrir `Main.java` y pulsar `Shift+F10`, o usar la configuración de ejecución **Main**
   generada por IntelliJ.

### Desde la terminal (sin IntelliJ)
```bash
javac -d out src/main/java/software/ulpgc/*.java
java -cp out software.ulpgc.Main
```
Con Maven instalado también se puede compilar con `mvn compile`.

### Salida esperada
```
Romina tiene 20 años
```
(La edad depende de la fecha actual. Este resultado corresponde a diciembre de 2026.)

## Estructura del proyecto

```
kata1/
├── pom.xml
├── README.md
├── .gitignore
└── src/main/java/software/ulpgc/
    ├── Person.java
    └── Main.java
```

- **Paquete base:** `software.ulpgc`.
- **`Person`**: clase de dominio implementada como `record`, con dos atributos privados y
  finales (`name` y `birthday`). Java genera el constructor y los métodos de consulta
  `name()` y `birthday()`. El método `age()` calcula un valor derivado: los años completos
  entre la fecha de nacimiento y hoy, con `Period.between(birthday, LocalDate.now())`.
- **`Main`**: punto de entrada. Solo orquesta el ejemplo: crea una `Person`, invoca sus
  métodos y muestra el resultado por consola. No contiene lógica de dominio.

### Decisiones de diseño
- **`record`** en lugar de una clase con getters escritos a mano: la entidad es inmutable
  y solo transporta datos más un cálculo, así que el `record` evita código repetitivo y
  garantiza que los atributos sean `private final`.
- **`Period.between`** en lugar de dividir los días entre 365: la división no tiene en
  cuenta los años bisiestos y puede dar un año de más cerca del cumpleaños. `Period`
  calcula los años de calendario completos.

## Flujo Git

Ramas del repositorio:

| Rama | Uso |
|------|-----|
| `master` | Rama principal con la versión final evaluable |
| `develop` | Rama de integración del trabajo |
| `develop-rep1` | Repetición 1 de la kata |
| `develop-rep2` | Repetición 2 de la kata |
| `develop-rep3` | Repetición 3 de la kata |

Proceso seguido en cada repetición:
1. Crear la rama `develop-repN` a partir de `develop`.
2. Borrar el código de la repetición anterior y volver a escribirlo desde cero.
3. Hacer commits pequeños (creación, implementación y prueba/limpieza).
4. Push de `develop-repN` a GitHub.
5. Merge de `develop-repN` en `develop` y push.
6. Merge de `develop` en `master` y push.

Todo el flujo se hizo desde IntelliJ IDEA: `Ctrl+K` (commit), `Ctrl+Shift+K` (push),
*Git → Merge…* (merge) y el widget de ramas (crear rama y checkout).

## Repeticiones de la kata

| Rep | Rama | Duración aprox. | Variación introducida |
|-----|------|-----------------|------------------------|
| 1 | `develop-rep1` | ~55 min | Clase `Person` con getters escritos a mano; edad calculada como días / 365 |
| 2 | `develop-rep2` | ~20 min | Edad calculada con `Period.between` para corregir el fallo de los años bisiestos |
| 3 | `develop-rep3` | ~10 min | `Person` convertida en `record`, eliminando el constructor y los getters manuales |

Las duraciones se han obtenido de las horas de los commits. La reducción de tiempo
refleja la mayor soltura con el IDE y con el flujo Git.

## Shortcuts utilizados (Windows)

| Shortcut | Uso |
|----------|-----|
| `Shift+Shift` | Buscar en todo el proyecto |
| `Ctrl+N` | Buscar una clase |
| `Ctrl+E` | Ficheros recientes |
| `Ctrl+B` | Ir a la declaración |
| `Ctrl+Space` | Autocompletar |
| `psvm` / `sout` | Plantillas de `main` y `System.out.println` |
| `Alt+Enter` | Arreglo rápido (por ejemplo, importar `LocalDate`) |
| `Alt+Insert` | Generar constructor y getters (repetición 1) |
| `Ctrl+Alt+L` | Formatear el código |
| `Shift+F6` | Renombrar (refactorización) |
| `Shift+F10` / `Shift+F9` | Ejecutar / depurar |
| `Ctrl+F8` | Poner o quitar un breakpoint |
| `F8` / `F7` / `F9` | Step over / step into / continuar |
| `Alt+F8` | Evaluar una expresión durante la depuración |
| `Ctrl+K` / `Ctrl+Shift+K` | Commit / push |
| `Alt+9` | Ventana de Git (Log) |

## Verificación

### Ejecución
- Ejecutado desde `Main` (`Shift+F10`) y desde la configuración de ejecución generada.
- Compilado y ejecutado también desde la terminal con `javac`/`java`, fuera del IDE.

### Depuración
- **Breakpoint en el constructor**: en la cabecera del `record` (donde Java genera el
  constructor). Muestra los valores de `name` y `birthday` recibidos al crear la persona.
- **Breakpoint en el cálculo**: en la línea `return Period.between(...)` de `age()`. Con
  *Evaluate Expression* (`Alt+F8`) se evalúa `Period.between(birthday, LocalDate.now())`
  para ver los años, meses y días intermedios.

### Casos comprobados manualmente (fecha de referencia: 2026-12-02)

| Caso | Fecha de nacimiento | Resultado | Correcto |
|------|---------------------|-----------|----------|
| Cumple años hoy | 2006-12-02 | 20 | ✅ |
| Cumple años mañana | 2006-12-03 | 19 | ✅ (todavía no ha cumplido) |
| Nacido hoy | 2026-12-02 | 0 | ✅ |
| Nacido un 29 de febrero | 2004-02-29 | 22 | ✅ |
| Fecha futura | 2027-12-02 | -1 | ⚠️ No se valida (posible mejora) |

**Limitación conocida:** no se valida que la fecha de nacimiento no sea futura. Como
mejora, se podría añadir un constructor compacto en el `record` que lance
`IllegalArgumentException` en ese caso.

### Refactorización
Se renombró un método usando *Refactor → Rename* (`Shift+F6`), y IntelliJ actualizó
automáticamente todas sus referencias, sin búsqueda manual.

### Clone limpio
Para comprobar que el proyecto no depende de la carpeta original, se clonó desde GitHub
en otra carpeta y se ejecutó:

```bash
git clone https://github.com/FragsVoid/kata1.git kata1-check
cd kata1-check
javac -d out src/main/java/software/ulpgc/*.java
java -cp out software.ulpgc.Main
```

También se puede hacer desde IntelliJ con *File → New → Project from Version Control…*,
y ejecutar `Main` con `Shift+F10`. En ambos casos compila y muestra la salida esperada.

También se comprobó en GitHub que existen las ramas `master` y `develop`, además de las
tres ramas de repetición.

## Notas sobre el entorno

No hubo problemas de configuración del JDK. El proyecto usa JDK 21, definido en
`pom.xml` (`maven.compiler.source/target = 21`).
