# Práctica 11: Arreglos de Objetos, Matrices y Datos por Consola (`CentroDistribucion`)
**Introducción a las Ciencias de la Computación (Semestre 2027-1)**  
**Facultad de Ciencias, UNAM**

---

## Datos del alumno

> **Nota de privacidad:** Si publicas tu proyecto en un repositorio público de GitHub, **no es necesario que incluyas esta sección** en este archivo para proteger tu privacidad. Es suficiente con que tus datos completos estén registrados en la entrega directa de Google Classroom.

- **Nombre completo:** Hugo Tonatiuh Carrillo Bonilla
- **Número de cuenta:** 320026379
- **Correo institucional:** nicktea@ciencias.unam.mx

---

## Descripción de la práctica

Breve descripción de tu diseño de clases y de las pruebas implementadas.
> Este proyecto contiene dos clases mayores: CentroDistribucion y RutaReparto, que tienen una relación de composición. Además, contiene dos módulos estáticos que efectúan operaciones de análisis y resúmen

---

## Comandos para compilar, ejecutar y documentar

Ejecuta los siguientes comandos desde la terminal ubicado en la raíz de esta carpeta:

### 1. Compilación
```bash
javac src/* -d bin/
```

### 2. Ejecución de pruebas (`PruebaDistribucion`) y programa por consola (`ReporteCentro`)
```bash
java -cp bin/ PruebaDistribucion
java -cp bin/ ReporteCentro [NombreDelCentro] [Cargas]
```

### 3. Generación de documentación Javadoc
*(Asegúrate de haber creado los comentarios Javadoc con `@param` y `@return` de todos los constructores y métodos que implementaste antes de ejecutar el comando.)*
```bash
<Indicar comando>
```
Por mala gestión de tiempo no pude escribir documentación. En proyectos futuros escribiré la documentación a medida que avance en mi proyecto.

---

## Evidencia de ejecución

Copia y pega aquí la salida completa de `PruebaDistribucion` (incluyendo tus verificaciones en `[OK]` y tu prueba personalizada) y las ejecuciones de `ReporteCentro` (sin argumentos suficientes, con `Norte` y con `Centro Sur`):

```text
================================================================================
  ICC 2027-1 | VERIFICACION DE PRUEBAS: CENTRO DE DISTRIBUCION (PRACTICA 11)
================================================================================

>>> 1. PROBANDO ANALISIS TABULAR DE CARGAS (MATRIZ 2D):
[OK]    [1.1a] Promedio de Ruta-1 == 20.4
[OK]    [1.1a] Promedio de Ruta-0 == 12.4
[OK]    [1.1b] Promedio ante null == 0.0.
[OK]    [1.1b] Promedio ante arreglo vacio == 0.0.
[OK]    [1.2]  Arreglo de promedios por fila == { 12.4, 20.4, 10.4 }.
[OK]    [1.3a] Total de Dia.MARTES == 39.0. 
[OK]    [1.3a] Total de Dia.MIERCOLES == 47.5. 
[OK]    [1.3b] Total del dia ante dia null == 0.0.
[OK]    [1.3b] Total del dia ante matriz null == 0.0.
[OK]    [1.4]  Indice de ruta con mayor carga semanal == 1 .
[OK]    [1.4]  Indice de ruta con mayor carga semanal == -1 si null.

>>> 2. PROBANDO RUTAREPARTO (OBJETO PARA UNA FILA):
[OK]    [2.1a] Clave == "Ruta-0"
[OK]    [2.1a] Destino == "Monterrey"
[OK]    [2.1b] Peso de Dia.LUNES == 10.5
[OK]    [2.1b] Peso de Dia.MIERCOLES == 14.5
[OK]    [2.1b] Peso de null == 0.0.
[OK]    [2.2a] Carga total semanal de ruta0 == 62.0.
[OK]    [2.2b] Promedio diario de ruta0 == 12.4.
[OK]    [2.3]  toString() de ruta0 contiene "Ruta-0", "Monterrey" y "62.0"

>>> 3. PROBANDO CENTRODISTRIBUCION (TRANSFORMANDO TABLAS A OBJETOS):
[OK]    [2.4a] Cantidad de rutas == 3 .
[OK]    [2.4a] Obtener la RutaReparto del indice 1 tiene destino "Guadalajara".
[OK]    [2.4b] Obtener la RutaReparto con indice fuera de rango (10) devuelve null.
[OK]    [2.4b] Obtener la RutaReparto con indice fuera de rango (-1) devuelve null.
[OK]    [2.5]  Buscar "Ruta-1" devuelve indice 1.
[OK]    [2.5]  Buscar "Ruta-9" devuelve -1.
[OK]    [2.6a] Total del centro para Dia.MARTES == 39.0
[OK]    [2.6a] Total del centro para Dia.MIERCOLES == 47.5.
[OK]    [2.6b] La ruta con mayor carga semanal es el objeto cuya clave es "Ruta-1".

>>> 4. PROBANDO RETO (COPIA Y ORDENAMIENTO POR CARGA SEMANAL):
[OK]    [4.1a] El arreglo devuelto tiene tamano 3.
[OK]    [4.1a] El arreglo devuelto queda ordenado: Ruta-1, Ruta-0, Ruta-2.
[OK]    [4.1b] El arreglo interno del centro conserva su orden original: Ruta-0, Ruta-1, Ruta-2.

================================================================================
  RESUMEN FINAL: 31 de 31 pruebas exitosas.
================================================================================
11.4
Rutas ordenadas por ruta semanal: 
Ruta-00
Ruta-01

```

```text
$ java -cp bin/ ReporteCentro 
Este programa requiere dos o más argumentos para usarse.

$ java -cp bin/ ReporteCentro Norte  12.0 15.5 14.0 18.5 15.0
Nombre del centro: Norte 
Dias recibidos: 5 
Carga total: 75.00 
Promedio diario: 15.00 

$ java -cp bin/ ReporteCentro Sur 39.5 39.0 47.5 42.5 47.5
Nombre del centro: Sur 
Dias recibidos: 5 
Carga total: 216.00 
Promedio diario: 43.20 
```
---

## Preguntas de reflexión

1. **En la Parte 1 (`AnalisisCarga`), el cálculo de promedios por ruta pudo apoyarse directamente en un método diseñado para arreglos unidimensionales (`double[]`), mientras que la suma de un día específico necesitó un ciclo explícito recorriendo ruta por ruta. Explica por qué ocurre esta diferencia según la forma en que Java representa una matriz (`double[][]`).**
   > Porque una matriz en Java es en realidad una lista de listas, y mientras que los promedios aprovechan datos dentro de una misma lista, los métodos de columnas tienen que explotar datos a través de diferentes listas, que no tienen acceso entre sí.

2. **En la Parte 2.5 (`CentroDistribucion`), ¿tu implementación considera `"Ruta-0"` como algo diferente a `"ruta-0"`? Justifica qué ocurre con tu código en ese caso y qué pasaría si compararas cadenas usando `==` en lugar del método adecuado de `String`.**
   > Sí, los considera como cosas distintas porque nunca me tomé la molestia de aplanar las claves identificadoras de las rutas. La razón por la que deben de usarse métodos de String es porque, como son objetos, compara ubicaciones en memoria. En la mayoría de casos, como java funciona por referencia, no importa mucho.

3. **Al ejecutar `ReporteCentro` desde la terminal con los datos de `Norte` y de `Centro Sur`, ¿qué efecto tiene escribir comillas alrededor de `"Centro Sur"` sobre el arreglo `String[] args` que recibe `main`, y por qué en `ReporteCentro` basta revisar `args.length` sin necesidad de verificar `args == null`?**
   > Ninguno, porque el intérprete de Java entiende que es una String explícita.

4. **En `RutaReparto` y `CentroDistribucion` cada objeto guarda su propia información en atributos, pero ¿consideraste necesario definir atributos o crear instancias con `new` para usar `AnalisisCarga`? Explica cómo decidiste diseñar e invocar sus métodos y por qué.**
   > No, porque es un paquete que contiene métodos auxiliares que se usan *en referencia* a otros paquetes. Por eso mismo todo dentro de AnalisisCarga es estático.

---

## Comentarios adicionales sobre tu experiencia

Agrega aquí cualquier observación pertinente sobre el desarrollo de la práctica (por ejemplo: qué decisiones tomaste al diseñar tus métodos, qué partes te costaron más trabajo o dónde te atoraste).
> [Escribe aquí tus comentarios]
