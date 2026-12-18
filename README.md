# Java NetBeans Projects

Esta colección reúne **136 proyectos de Java** y **4 carpetas de ejercicios** sobre programación orientada a objetos, estructuras de datos y algoritmos. Cada proyecto se abre por separado en Apache NetBeans.

[Proyectos](#proyectos) · [Ejercicios sueltos](#ejercicios-sueltos) · [Inventario](#inventario) · [Verificación](#verificación)

## Por dónde empezar

| Para practicar | Abre el proyecto | Revisa el código |
| --- | --- | --- |
| Clases y figuras geométricas | [FigurasGeometricas](FigurasGeometricas/FigurasGeometricas/) | [ClasePrincipal.java](FigurasGeometricas/FigurasGeometricas/src/figurasgeometricas/ClasePrincipal.java) |
| Pilas, colas y listas dobles | [CineApp](CineApp/) | [CineApp.java](CineApp/src/cineapp/CineApp.java) |
| Árboles binarios de búsqueda | [BryanZambranoArboles](BryanZambranoArboles/) | [ABB.java](BryanZambranoArboles/src/bryanzambranoarboles/ABB.java) |
| Caminos mínimos | [Dijkstra](Dijkstra/) | [Dijkstra.java](Dijkstra/src/dijkstra/Dijkstra.java) |
| Árboles de expansión mínima | [Kruskal](Kruskal/) | [Kruskal.java](Kruskal/src/kruskal/Kruskal.java) |

## Cómo abrir un proyecto

1. Descarga el repositorio desde **Code → Download ZIP** y descomprímelo, o clónalo con Git.

   ```bash
   git clone https://github.com/BAZTP/Java-NetBeans-Projects.git
   ```

2. Busca el ejercicio en el [índice de proyectos](#proyectos). El enlace de la primera columna lleva a la carpeta exacta, incluso cuando hay varias con el mismo nombre.
3. En Apache NetBeans, selecciona **Archivo → Abrir proyecto**. Para Ant, elige la carpeta que contiene `build.xml` y `nbproject/`. Para Maven, elige la que contiene `pom.xml`.
4. Configura un JDK compatible con la versión indicada en el índice. Si NetBeans conserva rutas del equipo de origen, vuelve a seleccionar la plataforma Java y comprueba la ruta de `user.properties.file` en `nbproject/private/private.properties`.
5. Usa **Limpiar y construir** para generar archivos locales y **F6** para ejecutar. Si NetBeans pide una clase principal, consulta la columna **Inicio**.

También puedes ejecutar uno de los 28 JAR incluidos. Por ejemplo, desde la raíz del repositorio y con un JDK compatible con Java 18, ejecuta el siguiente comando.

```bash
java -jar Dijkstra/dist/Dijkstra.jar
```

## Proyectos

Hay **134 proyectos Ant** y **2 Maven**. Se agrupan por el nombre de la carpeta principal. La columna **Fuentes** cuenta los archivos Java de cada proyecto, sin sumar los proyectos anidados. La columna **Inicio** enlaza al archivo que contiene el método `main`. La columna **JAR** indica si el ZIP incluía una distribución compilada.

<details>
<summary><strong>A y B</strong> · 34 proyectos</summary>

| Carpeta | Tipo | Java | Fuentes | Inicio | JAR |
| --- | --- | ---: | ---: | --- | --- |
| [Arquitectura](Arquitectura/) | Ant | 18 | 1 | [Ver clase](Arquitectura/src/arquitectura/Arquitectura.java) | — |
| [Arquitectura2](Arquitectura2/) | Ant | 18 | 1 | [Ver clase](Arquitectura2/src/arquitectura2/Arquitectura2.java) | — |
| [BATZ2_1](BATZ2_1/) | Ant | 18 | 1 | [Ver clase](BATZ2_1/src/batz2_1/BATZ2_1.java) | [JAR](BATZ2_1/dist/BATZ2_1.jar) |
| [BAZT](BAZT/BAZT/) | Ant | 18 | 2 | [Ver clase](BAZT/BAZT/src/bazt/BAZT.java) | — |
| [BAZT2](BAZT2/) | Ant | 18 | 3 | [Ver clase](BAZT2/src/bazt2/BAZT2.java) | — |
| [BooleanPOO](BooleanPOO/) | Ant | 18 | 2 | [Ver clase](BooleanPOO/src/booleanpoo/BooleanPOO.java) | — |
| [Bryan Zambrano Clase Vehiculo Version 2 / Vehiculo2](Bryan%20Zambrano%20Clase%20Vehiculo%20Version%202/Vehiculo2/) | Ant | 18 | 2 | [Ver clase](Bryan%20Zambrano%20Clase%20Vehiculo%20Version%202/Vehiculo2/src/vehiculo/Vehiculoversion2.java) | — |
| [Bryan Zambrano Clase Vehiculo / Vehiculo](Bryan%20Zambrano%20Clase%20Vehiculo/Vehiculo/) | Ant | 18 | 2 | [Ver clase](Bryan%20Zambrano%20Clase%20Vehiculo/Vehiculo/src/vehiculo/Vehiculo.java) | — |
| [Bryan ZambranoExamen3](Bryan%20ZambranoExamen3/) | Ant | 18 | 4 | [Ver clase](Bryan%20ZambranoExamen3/src/bryan/zambranoexamen3/BryanZambranoExamen3.java) | [JAR](Bryan%20ZambranoExamen3/dist/Bryan_ZambranoExamen3.jar) |
| [BryanZambrano](BryanZambrano/) | Ant | 18 | 1 | [Ver clase](BryanZambrano/src/bryanzambrano/BryanZambrano.java) | — |
| [BryanZambranoAbastractaFiguras](BryanZambranoAbastractaFiguras/) | Ant | 18 | 6 | [Ver clase](BryanZambranoAbastractaFiguras/src/abstracta/BryanZambranoAbstractaFiguras.java) | — |
| [BryanZambranoArboles](BryanZambranoArboles/) | Ant | 18 | 2 | [Ver clase](BryanZambranoArboles/src/bryanzambranoarboles/BryanZambranoArboles.java) | [JAR](BryanZambranoArboles/dist/BryanZambranoArboles.jar) |
| [BryanZambranoCaminoMinimo2.1](BryanZambranoCaminoMinimo2.1/) | Ant | 18 | 8 | [Ver clase](BryanZambranoCaminoMinimo2.1/src/cpcs324_project1_phase1/Application.java) | — |
| [BryanZambranoCaminoMinimoEstructuradeDatos](BryanZambranoCaminoMinimoEstructuradeDatos/) | Ant | 18 | 3 | [Ver clase](BryanZambranoCaminoMinimoEstructuradeDatos/src/bryanzambranocaminominimoestructuradedatos/BryanZambranoCaminoMinimoEstructuradeDatos.java) | [JAR](BryanZambranoCaminoMinimoEstructuradeDatos/dist/BryanZambranoCaminoMinimoEstructuradeDatos.jar) |
| [BryanZambranoCorrecciondelExamenPOO2](BryanZambranoCorrecciondelExamenPOO2/) | Ant | 18 | 2 | [Ver clase](BryanZambranoCorrecciondelExamenPOO2/src/bryanzambranocorrecciondelexamenpoo2/BryanZambranoCorrecciondelExamenPOO2.java) | [JAR](BryanZambranoCorrecciondelExamenPOO2/dist/BryanZambranoCorrecciondelExamenPOO2.jar) |
| [BryanZambranoCorreccionPOO2](BryanZambranoCorreccionPOO2/) | Ant | 18 | 2 | [Ver clase](BryanZambranoCorreccionPOO2/src/bryanzambranocorreccionpoo2/BryanZambranoCorreccionPOO2.java) | — |
| [BryanZambranoCorrecionProgramacionOrientadaObjetos](BryanZambranoCorrecionProgramacionOrientadaObjetos/) | Ant | 18 | 2 | [Ver clase](BryanZambranoCorrecionProgramacionOrientadaObjetos/src/bryanzambranocorrecionprogramacionorientadaobjetos/BryanZambranoCorrecionProgramacionOrientadaObjetos.java) | — |
| [BryanZambranoExamen2Algoritmos](BryanZambranoExamen2Algoritmos/) | Ant | 18 | 1 | [Ver clase](BryanZambranoExamen2Algoritmos/src/bryanzambranoexamen2algoritmos/BryanZambranoExamen2Algoritmos.java) | — |
| [BryanZambranoExamen2Ejercicio 1](BryanZambranoExamen2Ejercicio%201/) | Ant | 18 | 2 | [Ver clase](BryanZambranoExamen2Ejercicio%201/src/bryanzambranoexamen2ejercicio/pkg1/BryanZambranoExamen2Ejercicio1.java) | — |
| [BryanZambranoExamen2Ejercicio1 / Examen2BryanZambranoEstructura](BryanZambranoExamen2Ejercicio1/Examen2BryanZambranoEstructura/) | Ant | 18 | 4 | [Ver clase](BryanZambranoExamen2Ejercicio1/Examen2BryanZambranoEstructura/src/examen2bryanzambranoestructura/Examen2BryanZambranoEstructura.java) | — |
| [BryanZambranoExamen2Ejercicio2](BryanZambranoExamen2Ejercicio2/) | Ant | 18 | 2 | [Ver clase](BryanZambranoExamen2Ejercicio2/src/bryanzambranoexamen2ejercicio2/BryanZambranoExamen2Ejercicio2.java) | — |
| [BryanZambranoExamen3AnalisisAlgoritmos](BryanZambranoExamen3AnalisisAlgoritmos/) | Ant | 18 | 4 | [Ver clase](BryanZambranoExamen3AnalisisAlgoritmos/src/bryanzambranoexamen3analisisalgoritmos/BryanZambranoExamen3AnalisisAlgoritmos.java) | — |
| [BryanZambranoExamen3Estructura](BryanZambranoExamen3Estructura/) | Ant | 17 | 3 | [Ver clase](BryanZambranoExamen3Estructura/src/BryanZambranoExamen3Estructura/BryanZambranoExamen3Estructura.java) | — |
| [BryanZambranoExamenEstructuradeDatos](BryanZambranoExamenEstructuradeDatos/) | Ant | 18 | 2 | [Ver clase](BryanZambranoExamenEstructuradeDatos/src/bryanzambranoexamenestructuradedatos/BryanZambranoExamenEstructuradeDatos.java) | [JAR](BryanZambranoExamenEstructuradeDatos/dist/BryanZambranoExamenEstructuradeDatos.jar) |
| [BryanZambranoExamenEstructuradeDatos / BryanZambranoExamenEstructuradeDatos](BryanZambranoExamenEstructuradeDatos/BryanZambranoExamenEstructuradeDatos/) | Ant | 18 | 2 | [Ver clase](BryanZambranoExamenEstructuradeDatos/BryanZambranoExamenEstructuradeDatos/src/bryanzambranoexamenestructuradedatos/BryanZambranoExamenEstructuradeDatos.java) | [JAR](BryanZambranoExamenEstructuradeDatos/BryanZambranoExamenEstructuradeDatos/dist/BryanZambranoExamenEstructuradeDatos.jar) |
| [BryanZambranoListas](BryanZambranoListas/) | Ant | 17 | 2 | [Ver clase](BryanZambranoListas/src/bryanzambranolistas/BryanZambranoListas.java) | [JAR](BryanZambranoListas/dist/BryanZambranoListas.jar) |
| [BryanZambranoSumaMatriz](BryanZambranoSumaMatriz/) | Ant | 18 | 1 | [Ver clase](BryanZambranoSumaMatriz/src/bryanzambranosumamatriz/BryanZambranoSumaMatriz.java) | — |
| [BryanZambranoSumaMatrizEjercicio2](BryanZambranoSumaMatrizEjercicio2/) | Ant | 18 | 1 | [Ver clase](BryanZambranoSumaMatrizEjercicio2/src/bryanzambranosumamatrizejercicio2/BryanZambranoSumaMatrizEjercicio2.java) | — |
| [BryanZambranoSumaMatrizEjercicio3](BryanZambranoSumaMatrizEjercicio3/) | Ant | 18 | 1 | [Ver clase](BryanZambranoSumaMatrizEjercicio3/src/bryanzambranosumamatrizejercicio3/BryanZambranoSumaMatrizEjercicio3.java) | — |
| [BryanZambranoTareaBucles](BryanZambranoTareaBucles/) | Ant | 18 | 2 | [Ver clase](BryanZambranoTareaBucles/src/bryanzambranotareabucles/BryanZambranoTareaBucles.java) | — |
| [BryanZambranoTrabajoNro.3Arreglos bidimensionales](BryanZambranoTrabajoNro.3Arreglos%20bidimensionales/BryanZambranoTrabajoNro.3Arreglos%20bidimensionales/) | Ant | 17 | 1 | [Ver clase](BryanZambranoTrabajoNro.3Arreglos%20bidimensionales/BryanZambranoTrabajoNro.3Arreglos%20bidimensionales/src/bryanzambranotrabajonro/pkg3arreglos/bidimensionales/BryanZambranoTrabajoNro3ArreglosBidimensionales.java) | — |
| [BryanZambranoVector](BryanZambranoVector/) | Ant | 18 | 1 | [Ver clase](BryanZambranoVector/src/bryanzambranovector/BryanZambranoVector.java) | [JAR](BryanZambranoVector/dist/BryanZambranoVector.jar) |
| [BryanZambranoVectores](BryanZambranoVectores/) | Ant | 18 | 2 | [Ver clase](BryanZambranoVectores/src/bryanzambranovectores/BryanZambranoVectores.java) | [JAR](BryanZambranoVectores/dist/BryanZambranoVectores.jar) |
| [BusquedaBinaria](BusquedaBinaria/) | Ant | 18 | 1 | [Ver clase](BusquedaBinaria/src/busquedabinaria/BusquedaBinaria.java) | — |

</details>

<details>
<summary><strong>C</strong> · 30 proyectos</summary>

| Carpeta | Tipo | Java | Fuentes | Inicio | JAR |
| --- | --- | ---: | ---: | --- | --- |
| [CalculadoraCompiladores](CalculadoraCompiladores/) | Ant | 17 | 1 | [Ver clase](CalculadoraCompiladores/src/calculadoracompiladores/CalculadoraCompiladores.java) | — |
| [CalculadorCompiladores2](CalculadorCompiladores2/) | Ant | 18 | 1 | [Ver clase](CalculadorCompiladores2/src/calculadorcompiladores2/CalculadorCompiladores2.java) | — |
| [CaminoMinimo](CaminoMinimo/CaminoMinimo/) | Ant | 18 | 1 | [Ver clase](CaminoMinimo/CaminoMinimo/src/caminominimo/CaminoMinimo.java) | — |
| [CineApp](CineApp/) | Ant | 18 | 5 | [Ver clase](CineApp/src/cineapp/CineApp.java) | — |
| [Cinema](Cinema/) | Ant | 18 | 1 | [Ver clase](Cinema/src/cinema/Cinema.java) | [JAR](Cinema/dist/Cinema.jar) |
| [CinemaExample](CinemaExample/) | Ant | 18 | 2 | [Ver clase](CinemaExample/src/cinemaexample/CinemaExample.java) | — |
| [Clase2ProgramacionOrientadaObjetos](Clase2ProgramacionOrientadaObjetos/) | Ant | 18 | 1 | [Ver clase](Clase2ProgramacionOrientadaObjetos/src/clase2programacionorientadaobjetos/Clase2ProgramacionOrientadaObjetos.java) | — |
| [Clase3Estructuradedatosclase3 / Vector](Clase3Estructuradedatosclase3/Vector/) | Ant | 17 | 2 | [Ver clase](Clase3Estructuradedatosclase3/Vector/src/Clase3EstructuradedatosOrdenamiento3Metodos/Clase3EstructuradedatosOrdenamiento3Metodos.java) | — |
| [Clase4POO3](Clase4POO3/) | Ant | 18 | 2 | [Ver clase](Clase4POO3/src/clase4poo3/Clase4POO3.java) | — |
| [Clase4ProgramacionOrientadaObjetosOtroejercicio](Clase4ProgramacionOrientadaObjetosOtroejercicio/) | Ant | 18 | 1 | [Ver clase](Clase4ProgramacionOrientadaObjetosOtroejercicio/src/clase4programacionorientadaobjetosotroejercicio/Clase4ProgramacionOrientadaObjetosOtroejercicio.java) | — |
| [Clase4ProgramacionOrientaObjetosOperaciones2](Clase4ProgramacionOrientaObjetosOperaciones2/) | Ant | 18 | 1 | [Ver clase](Clase4ProgramacionOrientaObjetosOperaciones2/src/clase4programacionorientaobjetosoperaciones2/Clase4ProgramacionOrientaObjetosOperaciones2.java) | — |
| [Clase5.1ProgramacionOrientadaObjetos](Clase5.1ProgramacionOrientadaObjetos/) | Ant | 18 | 1 | [Ver clase](Clase5.1ProgramacionOrientadaObjetos/src/clase5/pkg1programacionorientadaobjetos/Clase51ProgramacionOrientadaObjetos.java) | — |
| [Clase5.2ProgramacionOrientadaObjeto](Clase5.2ProgramacionOrientadaObjeto/) | Ant | 18 | 1 | [Ver clase](Clase5.2ProgramacionOrientadaObjeto/src/clase5/pkg2programacionorientadaobjeto/Clase52ProgramacionOrientadaObjeto.java) | — |
| [Clase5.3ProgramacionOrientadaObjetoSeleccionAnidadaSwitch](Clase5.3ProgramacionOrientadaObjetoSeleccionAnidadaSwitch/) | Ant | 18 | 1 | [Ver clase](Clase5.3ProgramacionOrientadaObjetoSeleccionAnidadaSwitch/src/clase5/pkg3programacionorientadaobjetoseleccionanidadaswitch/Clase53ProgramacionOrientadaObjetoSeleccionAnidadaSwitch.java) | — |
| [Clase5ProgramacionOrientadaObjetos](Clase5ProgramacionOrientadaObjetos/) | Ant | 18 | 1 | [Ver clase](Clase5ProgramacionOrientadaObjetos/src/clase5programacionorientadaobjetos/Clase5ProgramacionOrientadaObjetos.java) | — |
| [Clase6ProgramacionOrientadaObjetos](Clase6ProgramacionOrientadaObjetos/) | Ant | 18 | 1 | [Ver clase](Clase6ProgramacionOrientadaObjetos/src/clase6programacionorientadaobjetos/Clase6ProgramacionOrientadaObjetos.java) | — |
| [ClaseA2_POO3](ClaseA2_POO3/) | Ant | 18 | 1 | [Ver clase](ClaseA2_POO3/src/clasea2_poo3/ClaseA2_POO3.java) | — |
| [ClaseA3POO3](ClaseA3POO3/) | Ant | 18 | 1 | [Ver clase](ClaseA3POO3/src/clasea3poo3/ClaseA3POO3.java) | — |
| [ClaseAPOO3](ClaseAPOO3/) | Ant | 18 | 1 | [Ver clase](ClaseAPOO3/src/claseapoo3/ClaseAPOO3.java) | — |
| [clasearraylistejemplo](clasearraylistejemplo/) | Ant | 18 | 1 | [Ver clase](clasearraylistejemplo/src/clasearraylistejemplo/Clasearraylistejemplo.java) | — |
| [clasearraylistejemplo2](clasearraylistejemplo2/) | Ant | 18 | 1 | [Ver clase](clasearraylistejemplo2/src/clasearraylistejemplo2/Clasearraylistejemplo2.java) | — |
| [clasearraylistejemplo3](clasearraylistejemplo3/) | Ant | 18 | 2 | [Ver clase](clasearraylistejemplo3/src/clasearraylistejemplo3/Clasearraylistejemplo3.java) | — |
| [ClaseFechaPOO](ClaseFechaPOO/) | Ant | 18 | 1 | [Ver clase](ClaseFechaPOO/src/clasefechapoo/ClaseFechaPOO.java) | — |
| [ClaseSringtoken](ClaseSringtoken/) | Ant | 18 | 1 | [Ver clase](ClaseSringtoken/src/clasesringtoken/ClaseSringtoken.java) | — |
| [ClaseStringtoken2](ClaseStringtoken2/) | Ant | 18 | 1 | [Ver clase](ClaseStringtoken2/src/clasestringtoken2/ClaseStringtoken2.java) | — |
| [cola](cola/) | Ant | 18 | 2 | [Ver clase](cola/src/cola/Cola.java) | — |
| [ColaPaisesBryanZambrano](ColaPaisesBryanZambrano/) | Ant | 18 | 2 | [Ver clase](ColaPaisesBryanZambrano/src/colapaisesbryanzambrano/ColaPaisesBryanZambrano.java) | [JAR](ColaPaisesBryanZambrano/dist/ColaPaisesBryanZambrano.jar) |
| [Colas](Colas/Colas/) | Ant | 17 | 3 | [Ver clase](Colas/Colas/src/colas/Colas.java) | [JAR](Colas/Colas/dist/Colas.jar) |
| [CorrecionPOO2_2](CorrecionPOO2_2/) | Ant | 18 | 1 | [Ver clase](CorrecionPOO2_2/src/correcionpoo2_2/CorrecionPOO2_2.java) | — |
| [Cuestionario de investigacion practica 2 / Practica2Rectangulo](Cuestionario%20de%20investigacion%20practica%202/Practica2Rectangulo/) | Ant | 18 | 2 | [Ver clase](Cuestionario%20de%20investigacion%20practica%202/Practica2Rectangulo/src/practica2rectangulo/Practica2Rectangulo.java) | — |

</details>

<details>
<summary><strong>D a F</strong> · 23 proyectos</summary>

| Carpeta | Tipo | Java | Fuentes | Inicio | JAR |
| --- | --- | ---: | ---: | --- | --- |
| [DAJL](DAJL/DAJL/) | Ant | 18 | 2 | [Ver clase](DAJL/DAJL/src/dajl/DAJL.java) | [JAR](DAJL/DAJL/dist/DAJL.jar) |
| [DeberArquitecturaALUSimulador](DeberArquitecturaALUSimulador/) | Ant | 18 | 1 | [Ver clase](DeberArquitecturaALUSimulador/src/deberarquitecturaalusimulador/DeberArquitecturaALUSimulador.java) | — |
| [DeberBryanZambranoAlgoritmosdeOrdenamiento](DeberBryanZambranoAlgoritmosdeOrdenamiento/) | Ant | 18 | 2 | [Ver clase](DeberBryanZambranoAlgoritmosdeOrdenamiento/src/deberbryanzambranoalgoritmosdeordenamiento/DeberBryanZambranoAlgoritmosdeOrdenamiento.java) | [JAR](DeberBryanZambranoAlgoritmosdeOrdenamiento/dist/DeberBryanZambranoAlgoritmosdeOrdenamiento.jar) |
| [DeberDoWhileProgramacionOrientadaObjetosBryanZambrano](DeberDoWhileProgramacionOrientadaObjetosBryanZambrano/) | Ant | 18 | 1 | [Ver clase](DeberDoWhileProgramacionOrientadaObjetosBryanZambrano/src/deberdowhileprogramacionorientadaobjetosbryanzambrano/DeberDoWhileProgramacionOrientadaObjetosBryanZambrano.java) | — |
| [dijks](dijks/) | Ant | 18 | 1 | [Ver clase](dijks/src/dijks/Dijks.java) | — |
| [Dijkstra](Dijkstra/) | Ant | 18 | 1 | [Ver clase](Dijkstra/src/dijkstra/Dijkstra.java) | [JAR](Dijkstra/dist/Dijkstra.jar) |
| [EjemploHashTable](EjemploHashTable/) | Ant | 18 | 1 | [Ver clase](EjemploHashTable/src/ejemplohashtable/EjemploHashTable.java) | — |
| [EjemploHashTable2](EjemploHashTable2/) | Ant | 18 | 1 | [Ver clase](EjemploHashTable2/src/ejemplohashtable2/EjemploHashTable2.java) | — |
| [EjemploHashTable3](EjemploHashTable3/) | Ant | 18 | 1 | [Ver clase](EjemploHashTable3/src/ejemplohashtable3/EjemploHashTable3.java) | — |
| [EjemploIterador](EjemploIterador/) | Ant | 18 | 1 | [Ver clase](EjemploIterador/src/ejemploiterador/EjemploIterador.java) | — |
| [Ejercicio1TareaEstructuradeSeleccionProgramacionOrientadaaObjetos](Ejercicio1TareaEstructuradeSeleccionProgramacionOrientadaaObjetos/) | Ant | 18 | 1 | [Ver clase](Ejercicio1TareaEstructuradeSeleccionProgramacionOrientadaaObjetos/src/ejercicio1tareaestructuradeseleccionprogramacionorientadaaobjetos/Ejercicio1TareaEstructuradeSeleccionProgramacionOrientadaaObjetos.java) | — |
| [Ejercicio2TareaEstructuradeSeleccionProgramacionOrientadaaObjetos](Ejercicio2TareaEstructuradeSeleccionProgramacionOrientadaaObjetos/) | Ant | 18 | 1 | [Ver clase](Ejercicio2TareaEstructuradeSeleccionProgramacionOrientadaaObjetos/src/ejercicio2tareaestructuradeseleccionprogramacionorientadaaobjetos/Ejercicio2TareaEstructuradeSeleccionProgramacionOrientadaaObjetos.java) | — |
| [EjercicioHyP](EjercicioHyP/) | Ant | 18 | 5 | [Ver clase](EjercicioHyP/src/ejerciciohyp/EjercicioHyP.java) | [JAR](EjercicioHyP/dist/EjercicioHyP.jar) |
| [EjercicioProgramacionOrientada Objetos martes 11 / JavaApplication2](EjercicioProgramacionOrientada%20Objetos%20martes%2011/JavaApplication2/) | Ant | 18 | 1 | [Ver clase](EjercicioProgramacionOrientada%20Objetos%20martes%2011/JavaApplication2/src/javaapplication2/JavaApplication2.java) | — |
| [EjercicioProgramacionOrientada Objetos martes 11 / JavaApplication3](EjercicioProgramacionOrientada%20Objetos%20martes%2011/JavaApplication3/) | Ant | 18 | 1 | [Ver clase](EjercicioProgramacionOrientada%20Objetos%20martes%2011/JavaApplication3/src/javaapplication3/JavaApplication3.java) | — |
| [EjercicioProgramacionOrientada Objetos martes 11 / JavaApplication4](EjercicioProgramacionOrientada%20Objetos%20martes%2011/JavaApplication4/) | Ant | 18 | 1 | [Ver clase](EjercicioProgramacionOrientada%20Objetos%20martes%2011/JavaApplication4/src/javaapplication4/JavaApplication4.java) | — |
| [EjercicioProgramacionOrientada Objetos martes 11 / JavaApplication5](EjercicioProgramacionOrientada%20Objetos%20martes%2011/JavaApplication5/) | Ant | 18 | 1 | [Ver clase](EjercicioProgramacionOrientada%20Objetos%20martes%2011/JavaApplication5/src/javaapplication5/JavaApplication5.java) | [JAR](EjercicioProgramacionOrientada%20Objetos%20martes%2011/JavaApplication5/dist/JavaApplication5.jar) |
| [Estructuraclase1](Estructuraclase1/) | Maven | 18 | 1 | [Ver clase](Estructuraclase1/src/main/java/com/mycompany/estructuraclase1/Estructuraclase1.java) | — |
| [Estudiando](Estudiando/) | Ant | 18 | 1 | [Ver clase](Estudiando/src/estudiando/Estudiando.java) | — |
| [Examen2BryanZambranoEstructura](Examen2BryanZambranoEstructura/Examen2BryanZambranoEstructura/) | Ant | 18 | 2 | [Ver clase](Examen2BryanZambranoEstructura/Examen2BryanZambranoEstructura/src/examen2bryanzambranoestructura/Examen2BryanZambranoEstructura.java) | — |
| [ExamenFinalEstructura de Datos Bryan Zambrano](ExamenFinalEstructura%20de%20Datos%20Bryan%20Zambrano/) | Ant | 17 | 6 | [Ver clase](ExamenFinalEstructura%20de%20Datos%20Bryan%20Zambrano/src/ExamenFinalEstructuradeDatos/ExamenFinalEstructuradeDatos.java) | — |
| [FigurasGeometricas](FigurasGeometricas/FigurasGeometricas/) | Ant | 8 | 7 | [Ver clase](FigurasGeometricas/FigurasGeometricas/src/figurasgeometricas/ClasePrincipal.java) | [JAR](FigurasGeometricas/FigurasGeometricas/dist/FigurasGeometricas.jar) |
| [FormatoFecha](FormatoFecha/FormatoFecha/) | Ant | 18 | 3 | [Ver clase](FormatoFecha/FormatoFecha/src/formatofecha/FormatoFecha.java) | — |

</details>

<details>
<summary><strong>H a K</strong> · 18 proyectos</summary>

| Carpeta | Tipo | Java | Fuentes | Inicio | JAR |
| --- | --- | ---: | ---: | --- | --- |
| [HERENCIA](HERENCIA/) | Ant | 18 | 3 | [Ver clase](HERENCIA/src/herencia/HERENCIA.java) | — |
| [HerenciaDeber](HerenciaDeber/) | Ant | 18 | 4 | [Ver clase](HerenciaDeber/src/herenciadeber/HerenciaDeber.java) | [JAR](HerenciaDeber/dist/HerenciaDeber.jar) |
| [HolaMundo](HolaMundo/HolaMundo/) | Ant | 17 | 2 | [Ver clase](HolaMundo/HolaMundo/src/OperacionesEstructuradeDatos/Clase1EstructuradeDatosOperaciones.java) | — |
| [HolaMundo / HolaMundo / mavenproject1](HolaMundo/HolaMundo/mavenproject1/) | Maven | 18 | 1 | [Ver clase](HolaMundo/HolaMundo/mavenproject1/src/main/java/com/mycompany/mavenproject1/Mavenproject1.java) | — |
| [Informe1Ejercicio1ProgramacionOrientadaObjetos](Informe1Ejercicio1ProgramacionOrientadaObjetos/) | Ant | 18 | 1 | [Ver clase](Informe1Ejercicio1ProgramacionOrientadaObjetos/src/informe1ejercicio1estructutadatos/Informe1Ejercicio1EstructutaDatos.java) | — |
| [Informe1Ejercicio2ProgramacionOrientadaObjetos](Informe1Ejercicio2ProgramacionOrientadaObjetos/) | Ant | 18 | 1 | [Ver clase](Informe1Ejercicio2ProgramacionOrientadaObjetos/src/informeejercicio2estructuradatos/InformeEjercicio2EstructuraDatos.java) | — |
| [Informe1Ejercicio3CopiaProgramacionOrientadaObjetos](Informe1Ejercicio3CopiaProgramacionOrientadaObjetos/) | Ant | 18 | 1 | [Ver clase](Informe1Ejercicio3CopiaProgramacionOrientadaObjetos/src/informe1ejercicio3estructuradatos/Informe1Ejercicio3EstructuraDatos.java) | — |
| [Informe1Ejercicio3ProgramacionOrientadaObjetos](Informe1Ejercicio3ProgramacionOrientadaObjetos/) | Ant | 18 | 2 | [Ver clase](Informe1Ejercicio3ProgramacionOrientadaObjetos/src/Ejercicio3ProgramacionOrientadaObjetos/Ejercicio3ProgramacionOrientadaObjetos.java) | — |
| [Informe4Cuestionario](Informe4Cuestionario/) | Ant | 18 | 1 | [Ver clase](Informe4Cuestionario/src/informe4cuestionario/Informe4Cuestionario.java) | — |
| [interfaces](interfaces/interfaces/) | Ant | 18 | 4 | [Ver clase](interfaces/interfaces/src/interfaces/Interfaces.java) | — |
| [Interfaces2](Interfaces2/Interfaces2/) | Ant | 18 | 5 | [Ver clase](Interfaces2/Interfaces2/src/interfaces2/Interfaces2.java) | — |
| [JavaApplication114](JavaApplication114/) | Ant | 18 | 2 | [Ver clase](JavaApplication114/src/javaapplication114/JavaApplication114.java) | — |
| [JavaApplication117](JavaApplication117/) | Ant | 18 | 1 | [Ver clase](JavaApplication117/src/javaapplication117/JavaApplication117.java) | — |
| [JavaApplication49](JavaApplication49/) | Ant | 18 | 1 | [Ver clase](JavaApplication49/src/javaapplication49/JavaApplication49.java) | — |
| [JavaApplication56](JavaApplication56/) | Ant | 18 | 1 | [Ver clase](JavaApplication56/src/javaapplication56/JavaApplication56.java) | — |
| [JavaApplication62](JavaApplication62/) | Ant | 18 | 1 | [Ver clase](JavaApplication62/src/javaapplication62/JavaApplication62.java) | — |
| [JavaApplication68](JavaApplication68/) | Ant | 18 | 1 | [Ver clase](JavaApplication68/src/javaapplication68/JavaApplication68.java) | — |
| [Kruskal](Kruskal/) | Ant | 18 | 1 | [Ver clase](Kruskal/src/kruskal/Kruskal.java) | [JAR](Kruskal/dist/Kruskal.jar) |

</details>

<details>
<summary><strong>L a P</strong> · 22 proyectos</summary>

| Carpeta | Tipo | Java | Fuentes | Inicio | JAR |
| --- | --- | ---: | ---: | --- | --- |
| [Listas](Listas/) | Ant | 18 | 1 | [Ver clase](Listas/src/listas/Listas.java) | — |
| [ListasEDD](ListasEDD/) | Ant | 18 | 1 | [Ver clase](ListasEDD/src/listasedd/ListasEDD.java) | [JAR](ListasEDD/dist/ListasEDD.jar) |
| [Matricula](Matricula/) | Ant | 18 | 4 | [Ver clase](Matricula/src/matricula/Matricula.java) | [JAR](Matricula/dist/Matricula.jar) |
| [MatriculaApp](MatriculaApp/) | Ant | 18 | 1 | [Ver clase](MatriculaApp/src/matriculaapp/MatriculaApp.java) | — |
| [MusicSegments](MusicSegments/) | Ant | 18 | 1 | [Ver clase](MusicSegments/src/musicsegments/MusicSegments.java) | — |
| [MusicSegments2](MusicSegments2/) | Ant | 18 | 1 | [Ver clase](MusicSegments2/src/musicsegments2/MusicSegments2.java) | — |
| [OrdenarLista](OrdenarLista/) | Ant | 18 | 1 | [Ver clase](OrdenarLista/src/ordenarlista/OrdenarLista.java) | — |
| [Pila](Pila/) | Ant | 18 | 1 | [Ver clase](Pila/src/pila/Pila.java) | — |
| [Pilas](Pilas/) | Ant | 18 | 1 | [Ver clase](Pilas/src/pilas/Pilas.java) | [JAR](Pilas/dist/Pilas.jar) |
| [potLongPOO](potLongPOO/) | Ant | 18 | 1 | [Ver clase](potLongPOO/src/potlongpoo/PotLongPOO.java) | — |
| [Practica1Ejercicio1](Practica1Ejercicio1/) | Ant | 18 | 1 | [Ver clase](Practica1Ejercicio1/src/practica1ejercicio1/Practica1Ejercicio1.java) | — |
| [Practica1Ejercicio2](Practica1Ejercicio2/) | Ant | 18 | 1 | [Ver clase](Practica1Ejercicio2/src/practica1ejercicio2/Practica1Ejercicio2.java) | — |
| [Practica1EstructuradeDatos](Practica1EstructuradeDatos/) | Ant | 18 | 1 | [Ver clase](Practica1EstructuradeDatos/src/practica1estructuradedatos/Practica1EstructuradeDatos.java) | [JAR](Practica1EstructuradeDatos/dist/Practica1EstructuradeDatos.jar) |
| [Practica2EstructurasDeDatos](Practica2EstructurasDeDatos/) | Ant | 18 | 2 | [Ver clase](Practica2EstructurasDeDatos/src/practica2estructurasdedatos/Practica2EstructurasDeDatos.java) | — |
| [Practica2EstructurasDeDatosNew / Practica2EstructurasDeDatos](Practica2EstructurasDeDatosNew/Practica2EstructurasDeDatos/) | Ant | 18 | 3 | [Ver clase](Practica2EstructurasDeDatosNew/Practica2EstructurasDeDatos/src/practica2estructurasdedatos/Practica2EstructurasDeDatos.java) | — |
| [Practica2Rectangulo](Practica2Rectangulo/Practica2Rectangulo/) | Ant | 18 | 2 | [Ver clase](Practica2Rectangulo/Practica2Rectangulo/src/practica2rectangulo/Practica2Rectangulo.java) | — |
| [Practica3ClaseDate](Practica3ClaseDate/) | Ant | 18 | 1 | [Ver clase](Practica3ClaseDate/src/practica3clasedate/Practica3ClaseDate.java) | — |
| [Practica3ClaseString](Practica3ClaseString/) | Ant | 18 | 1 | [Ver clase](Practica3ClaseString/src/practica3clasestring/Practica3ClaseString.java) | — |
| [Practica5](Practica5/) | Ant | 18 | 6 | [Ver clase](Practica5/src/practica5/Practica5.java) | — |
| [Prueba](Prueba/) | Ant | 18 | 4 | [Ver clase](Prueba/src/abstracta/Prueba.java) | — |
| [PruebaFechaPOO](PruebaFechaPOO/) | Ant | 18 | 2 | [Ver clase](PruebaFechaPOO/src/pruebafechapoo/PruebaFechaPOO.java) | — |
| [PruebaFechaPOO2](PruebaFechaPOO2/) | Ant | 18 | 2 | [Ver clase](PruebaFechaPOO2/src/pruebafechapoo2/PruebaFechaPOO2.java) | — |

</details>

<details>
<summary><strong>S a V</strong> · 9 proyectos</summary>

| Carpeta | Tipo | Java | Fuentes | Inicio | JAR |
| --- | --- | ---: | ---: | --- | --- |
| [Suma](Suma/) | Ant | 18 | 1 | [Ver clase](Suma/src/suma/Suma.java) | — |
| [SumaProgramacionOrientadaenObjetos](SumaProgramacionOrientadaenObjetos/) | Ant | 18 | 1 | [Ver clase](SumaProgramacionOrientadaenObjetos/src/sumaprogramacionorientadaenobjetos/SumaProgramacionOrientadaenObjetos.java) | — |
| [TreeMain](TreeMain/) | Ant | 18 | 4 | [Ver clase](TreeMain/src/treemain/TreeMain.java) | [JAR](TreeMain/dist/TreeMain.jar) |
| [Vector](Vector/) | Ant | 18 | 1 | [Ver clase](Vector/src/vector/Vector.java) | [JAR](Vector/dist/Vector.jar) |
| [Vector2OrdenamientoEstructuraDatos / Vector](Vector2OrdenamientoEstructuraDatos/Vector/) | Ant | 17 | 2 | [Ver clase](Vector2OrdenamientoEstructuraDatos/Vector/src/vector/Vector.java) | — |
| [VectoresEstructuradedatosclase2 / VectoresEstructuradedatos](VectoresEstructuradedatosclase2/VectoresEstructuradedatos/) | Ant | 17 | 2 | [Ver clase](VectoresEstructuradedatosclase2/VectoresEstructuradedatos/src/vectoresestructuradedatos/Clase2EstructuradeDatosVectores.java) | — |
| [VectoresOrdenamienamientoEstructuradeDatos / Vector](VectoresOrdenamienamientoEstructuradeDatos/Vector/) | Ant | 17 | 2 | [Ver clase](VectoresOrdenamienamientoEstructuradeDatos/Vector/src/vector/Vector.java) | — |
| [Vehiculo / Diagramas](Vehiculo/Diagramas/) | Ant | 18 | 4 | [Ver clase](Vehiculo/Diagramas/src/diagramas/Diagramas.java) | — |
| [VehiculoHerencia](VehiculoHerencia/) | Ant | 18 | 5 | [Ver clase](VehiculoHerencia/src/vehiculoherencia/VehiculoHerencia.java) | [JAR](VehiculoHerencia/dist/VehiculoHerencia.jar) |

</details>

## Ejercicios sueltos

Estas carpetas contienen fuentes y un manifiesto. En NetBeans puedes usar **Nuevo proyecto → Java con fuentes existentes** y seleccionar la carpeta `src` correspondiente.

| Carpeta | Archivos Java | Comprobación |
| --- | ---: | --- |
| [Clase2](Clase2/src/) | 1 | Compila |
| [Clase2EstructuradeDatosVectores](Clase2EstructuradeDatosVectores/src/) | 2 | Compila |
| [JavaApplication24](JavaApplication24/src/) | 1 | Falta una llave de cierre |
| [MetosVectores](MetosVectores/src/) | 1 | Compila |

[JavaApplication24.java](JavaApplication24/src/javaapplication24/JavaApplication24.java) conserva el contenido original. Para compilarlo en una copia local, añade una línea con `}` al final del archivo para cerrar la clase.

[JavaApplication115](JavaApplication115/nbproject/private/) contiene únicamente dos archivos de preferencias. El ZIP de origen no incluye código fuente para esa carpeta.

## Inventario

El repositorio contiene las **1.939 rutas de archivo** del ZIP, organizadas bajo las carpetas de cada ejercicio. El README y el archivo `.gitignore` del repositorio se cuentan aparte. Git omite las carpetas vacías del ZIP.

| Ubicación | Archivos | Contenido |
| --- | ---: | --- |
| Fuentes y configuración compartida | 1.071 | 261 archivos Java, 404 XML, 268 archivos de propiedades y 138 manifiestos |
| `build/` | 548 | 263 clases compiladas, 244 marcadores de NetBeans, 40 archivos de propiedades y 1 archivo `.rs` |
| `dist/` | 56 | 28 JAR y 28 archivos de instrucciones |
| `nbproject/private/` | 264 | 135 archivos de propiedades y 129 XML |
| **Total del ZIP** | **1.939** | **Todas las rutas incluidas** |

Para proteger datos personales en esta copia pública se sustituyeron un número de identificación y un teléfono por ceros en dos fuentes, dos clases compiladas y un JAR. También se anonimizaron rutas locales en 178 archivos de configuración y compilación. El resto de los archivos conserva los bytes del ZIP.

Los archivos de compilación y las preferencias del ZIP forman parte del historial de Git. Las reglas de [`.gitignore`](.gitignore) siguen evitando que se añadan por accidente archivos locales nuevos de esos tipos. Al abrir o recompilar un proyecto, NetBeans puede modificar los archivos que ya están bajo control de versiones.

## Verificación

- Las fuentes de los 136 proyectos compilaron por separado con el compilador de OpenJDK 21, usando los niveles de código fuente y destino declarados en cada proyecto. Hay 124 proyectos para Java 18, 11 para Java 17 y 1 para Java 8.
- Se comprobó que cada proyecto genera la clase principal configurada y que esta contiene el método `main`. Para los cuatro ejercicios sueltos se utilizó el nivel de Java 18.
- Se verificaron la integridad de los 28 JAR y sus clases principales. Los archivos de `build/` y `dist/` proceden del ZIP y pueden corresponder a compilaciones anteriores.

Las pruebas se limitaron a la compilación de las fuentes y la inspección de los archivos. Quedan sin comprobar la ejecución interactiva y las tareas propias de Ant, Maven y NetBeans.
