# Reproductor Universal de Contenidos

## Descripción

Este proyecto consiste en desarrollar un reproductor universal capaz de reproducir distintos tipos de contenido digital: canciones, videos y podcasts.

Mediante una interfaz llamada `Reproducible`, todos los contenidos comparten métodos comunes, aunque cada uno implementa su propia lógica de reproducción. La clase `Reproductor` puede gestionar cualquier objeto que implemente dicha interfaz sin necesitar conocer su tipo específico.

## Funcionamiento del programa

1. Se crea una lista de contenidos utilizando `List<Reproducible>`.
2. Se agregan cinco elementos de diferentes tipos: dos canciones, dos videos y un podcast.
3. El reproductor recorre la lista e inicia la reproducción de cada contenido.
4. Antes de reproducir, muestra el título y la duración formateada.
5. Cada objeto ejecuta su propio método `reproducir()`, mostrando los mensajes correspondientes a su tipo.
6. Al finalizar cada reproducción, el reproductor actualiza la cantidad de contenidos reproducidos y el tiempo total acumulado.
7. Finalmente, se muestran las estadísticas generales.

## Clases principales

### `Reproducible.java`
Interfaz que establece el contrato común para todos los contenidos reproducibles.

Define los siguientes métodos:
- `reproducir()`: ejecuta la reproducción del contenido.
- `getTitulo()`: obtiene el título.
- `getDuracionSegundos()`: obtiene la duración en segundos.
- `getDuracionFormateada()`: método por defecto que convierte la duración al formato minutos:segundos.

### `Cancion.java`
Implementa la interfaz `Reproducible` y representa una canción.

Contiene:
- Título.
- Artista.
- Duración en segundos.

Su método `reproducir()` muestra mensajes relacionados con la reproducción de audio, la decodificación de la pista estéreo y la activación del ecualizador.

### `Video.java`
Implementa la interfaz `Reproducible` y representa un video.

Contiene:
- Título.
- Resolución.
- Duración en segundos.
- Estado de los subtítulos.

Su método `reproducir()` muestra información sobre el renderizado de fotogramas, la sincronización del audio y el estado de los subtítulos.

### `Podcast.java`
Implementa la interfaz `Reproducible` y representa un episodio de podcast.

Contiene:
- Título.
- Nombre del programa.
- Número de episodio.
- Duración en segundos.

Su método `reproducir()` muestra información del episodio y mensajes relacionados con la carga del audio hablado y los marcadores de capítulos.

### `Reproductor.java`
Administra la reproducción de cualquier objeto que implemente `Reproducible`.

Sus responsabilidades son:
- Iniciar la reproducción de un contenido.
- Comprobar si el contenido recibido es `null`.
- Mostrar el título y la duración.
- Ejecutar el método `reproducir()` del objeto correspondiente.
- Contabilizar las reproducciones.
- Acumular el tiempo total reproducido.
- Mostrar las estadísticas finales.

### `Main.java`
Contiene el método principal del programa.

Crea los contenidos, los almacena en una lista, instancia el reproductor y ejecuta todas las reproducciones mediante un bucle `for-each`.

## Resultados esperados

El programa reproduce correctamente los cinco contenidos agregados a la lista.

| Contenido | Tipo | Duración |
|---|---|---:|
| Camino al Sur | Canción | 03:35 |
| Introducción a la herencia en Java | Video | 21:00 |
| Polimorfismo sin miedo | Podcast | 45:00 |
| Luna Eléctrica | Canción | 03:07 |
| Tour por la ciudad nocturna | Video | 09:00 |

**Estadísticas finales:**

- Contenidos reproducidos: 5.
- Tiempo total: 81 minutos y 42 segundos.
- Tiempo total formateado: `81:42`.

## Conceptos de programación aplicados

- **Interfaces:** definición de un contrato común mediante `Reproducible`.
- **Implementación de interfaces:** las clases `Cancion`, `Video` y `Podcast` implementan los métodos requeridos.
- **Polimorfismo:** el reproductor trabaja con diferentes tipos de objetos mediante una referencia de tipo `Reproducible`.
- **Sobrescritura de métodos (`@Override`):** cada contenido implementa su propia versión de `reproducir()`.
- **Métodos default:** utilización de un método con implementación dentro de una interfaz.
- **Colecciones:** almacenamiento de objetos mediante `ArrayList` y `List`.
- **Encapsulamiento:** utilización de atributos privados.
- **Validación de valores nulos:** comprobación de que el contenido recibido no sea `null`.
- **Separación de responsabilidades:** cada clase cumple una función específica.

## Tecnologías utilizadas

- Lenguaje: Java.
- Entorno de desarrollo: IntelliJ IDEA.
- Colecciones: `ArrayList` y `List`.
- Programación Orientada a Objetos.

## Ejecución del proyecto

<img width="592" height="772" alt="image" src="https://github.com/user-attachments/assets/33c912b4-04e5-464e-b9da-617c92284e05" />

## Estructura del proyecto

```text
ReproductorUniversal/
│
├── Reproducible.java
├── Cancion.java
├── Video.java
├── Podcast.java
├── Reproductor.java
├── Main.java
│
└── README.md
```

## Objetivo del ejercicio

Aplicar el concepto de interfaces y polimorfismo en Java mediante el desarrollo de un reproductor universal que permita gestionar distintos tipos de contenidos digitales utilizando una estructura común, facilitando la reutilización y la organización del código.

## Autor

Desarrollado por **Mateo Lionel Sosa**.
