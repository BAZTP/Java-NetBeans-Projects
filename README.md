# Java NetBeans Projects

Colección de ejercicios académicos de Java sobre programación orientada a objetos, estructuras de datos y algoritmos. Incluye 261 archivos Java distribuidos en 134 proyectos Ant, 2 proyectos Maven y 4 carpetas de ejercicios sin configuración de proyecto.

## Ejemplos para empezar

| Tema | Proyecto | Clase principal |
| --- | --- | --- |
| Figuras geométricas | [FigurasGeometricas](FigurasGeometricas/FigurasGeometricas/) | [ClasePrincipal.java](FigurasGeometricas/FigurasGeometricas/src/figurasgeometricas/ClasePrincipal.java) |
| Pilas, colas y listas dobles | [CineApp](CineApp/) | [CineApp.java](CineApp/src/cineapp/CineApp.java) |
| Árboles binarios de búsqueda | [BryanZambranoArboles](BryanZambranoArboles/) | [BryanZambranoArboles.java](BryanZambranoArboles/src/bryanzambranoarboles/BryanZambranoArboles.java) |
| Caminos mínimos | [Dijkstra](Dijkstra/) | [Dijkstra.java](Dijkstra/src/dijkstra/Dijkstra.java) |
| Árbol de expansión mínima | [Kruskal](Kruskal/) | [Kruskal.java](Kruskal/src/kruskal/Kruskal.java) |

## Cómo abrir un proyecto en Apache NetBeans

1. Descarga o clona el repositorio.
2. En **Archivo → Abrir proyecto**, selecciona la carpeta que contiene `build.xml` y `nbproject/` para Ant o `pom.xml` para Maven. Algunos proyectos están dentro de otra carpeta del mismo nombre.
3. Comprueba la versión de Java en `nbproject/project.properties` o `pom.xml`. La mayoría usa Java 18 y algunos ejercicios usan Java 17 u 8.
4. Ejecuta el proyecto con **F6**. Si NetBeans solicita una clase principal, selecciona la que contiene el método `main`.

Las carpetas [Clase2](Clase2/src/), [Clase2EstructuradeDatosVectores](Clase2EstructuradeDatosVectores/src/), [JavaApplication24](JavaApplication24/src/) y [MetosVectores](MetosVectores/src/) incluyen código fuente y un manifiesto. Para abrirlas en NetBeans, crea un proyecto Java con fuentes existentes y selecciona su carpeta `src`.

## Contenido de la colección

Se conserva la estructura de carpetas de los ejercicios. En dos ejemplos se sustituyeron datos personales por ceros. El repositorio excluye los archivos generados en `build/` y `dist/` y las preferencias locales de `nbproject/private/`.

La compilación individual de los proyectos está pendiente de verificación.
