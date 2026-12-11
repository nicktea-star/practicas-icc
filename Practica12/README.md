# Práctica 12: Herencia, Polimorfismo, Clases Abstractas e Interfaces
**Introducción a las Ciencias de la Computación (Semestre 2027-1)**  
**Facultad de Ciencias, UNAM**

---

## Datos de entrega

> **Nota:** Esta práctica se puede trabajar en parejas o de manera individual. Si trabajas en pareja, registra también los datos de tu compañero(a) y recuerda que ambos deben subir su archivo `.zip` indicando el nombre de su compañero(a) en `@author` y en este archivo.

- **Nombre completo:** Hugo Tonatiuh Carrillo Bonilla
- **Número de cuenta:** 320026379
- **Correo institucional:** nicktea@ciencias.unam.mx
- **Compañero(a) de equipo (si trabajaste en pareja):** El espíritu que vive en la computadora, del que famosamente habló Alan Perlis.

---

## Comandos para compilar, ejecutar y documentar

Ejecuta los siguientes comandos desde la terminal ubicado en la raíz de esta carpeta (`practica12/`):

### 1. Compilación
```bash
javac src/* -d bin/
```

### 2. Ejecución de pruebas (`PruebaMensajeria`)
```bash
java -cp /bin PruebaMensajeria
```

### 3. Generación de documentación Javadoc
*(Asegúrate de haber agregado comentarios Javadoc con `@param`, `@return` y `@author` antes de ejecutar el comando.)*
```bash
javadoc -d doc -author -version src/*.java
```

---

## Evidencia de ejecución

Pega aquí la salida completa de `PruebaMensajeria` en terminal mostrando todas las verificaciones en `[OK]`:

```text
================================================================================
  ICC 2027-1 | VERIFICACION DE PRUEBAS: MENSAJERIA Y FLOTA (PRACTICA 12)
================================================================================

>>> 1.A PROBANDO CLASE BASE ENVIO:
[OK]    [1.1a] Normalizacion de pesoKg (1.0) y tarifaBase (0.0)
[OK]    [1.2a] Costo base tras normalizar == 12.0
[OK]    [1.2b] Costo base normal (2.5 kg, $30.0) == 60.0
[OK]    [1.1b] Estado inicial pendiente (entregado == false)
[OK]    [1.1c] Primera llamada a marcarEntregado() devuelve true
[OK]    [1.1d] Segunda llamada consecutiva a marcarEntregado() devuelve false
[OK]    [1.1e] toString() incluye el codigo ENV-01

>>> 1.B PROBANDO SUBCLASE ENVIOORDINARIO:
[OK]    [1.3a] Entrega en sucursal aplica 15% de descuento (85.0)
[OK]    [1.3b] diasEstimados <= 0 se ajusta a 1
[OK]    [1.3c] Entrega a domicilio conserva costo completo (100.0)
[OK]    [1.3d] toString() antepone [Ordinario]

>>> 1.C PROBANDO SUBCLASE ENVIOEXPRESS:
[OK]    [1.4a] Express sin seguro (5 kg, tarifa 40) == 150.0
[OK]    [1.4b] Paquete de 5 kg permite activar seguro (180.0)
[OK]    [1.4c] Seguro puede desactivarse regresando a 150.0
[OK]    [1.4d] Paquete > 25 kg rechaza seguro (false) y conserva costo 450.0
[OK]    [1.4e] toString() antepone [Express]

>>> 2. PROBANDO CENTROMENSAJERIA (POLIMORFISMO POR HERENCIA):
[OK]    [2.1] Total inicial del corte (ignorando null) == 685.0
[OK]    [2.2a] asegurarExpressPendientes() solo logra asegurar 1 envio (x1)
[OK]    [2.2b] Nuevo total del corte tras asegurar x1 == 715.0
[OK]    [2.2c] EnvioExpress ya entregado no se asegura automaticamente (0)

>>> 3. PROBANDO CLASE ABSTRACTA UNIDADREPARTO Y FLOTA:
[OK]    [3.1a] CamionetaReparto 20.0 km == 200.0 y km <= 0 == 0.0
[OK]    [3.1b] MotoReparto valida cilindrada minima (>= 50 -> 125)
[OK]    [3.1c] MotoReparto 10.0 km == 35.0 y 20.0 km (con bono) == 95.0
[OK]    [3.2] Gasto total de flota en 20.0 km (ignorando null) == 295.0

>>> 4.1 PROBANDO INTERFAZ IMPRIMIBLE EN CENTROMENSAJERIA:
Nombre de la sucursal: Sucursal Norte

[FICHA UNIDAD] Envio ORD-01 | Peso en Kg: 5.0 | Tarifa base: 40.0 | Entregado : false
[FICHA UNIDAD] Envio EXP-01 | Peso en Kg: 5.0 | Tarifa base: 40.0 | Entregado : false
[FICHA UNIDAD] Camioneta CAM-07 | Conductor: Luis Mora
[FICHA UNIDAD] Moto MOT-03 | Conductor: Ana Ruiz
[OK]    [4.1a] imprimirFichas() imprime y cuenta los 4 elementos no nulos
[OK]    [4.1b] Fichas generadas por Envio y MotoReparto son validas

>>> PRUEBAS PROPIAS (1.5 EnvioInternacional, 2.2 y 4.2 Asegurable):
  [Pendiente] Agrega aqui tus verificaciones usando verificar(...).
[OK]    [1.5a] El constructor acepta códigos del TLCAN
[OK]    [1.5a] El constructor acepta códigos ISO
[OK]    [1.5a] El constructor corrige códigos que no sean de 2 letras
[OK]    [1.5b] calcularCosto() funciona correctamente con envios a Estados Unidos o Canada
[OK]    [1.5b] calcularCosto() funciona correctamente con envios a fuera de Norteamerica
[OK]    [1.5c] toString() tiene [Internacional] al principio
[OK]    [2.2] EnvioInternacional es compatible con CentroMensajeria
[OK]    [4.2a] Se puede hacer un arreglo de asegurables
[OK]    [4.2b] Las camionetas tienen seguro de 120000

================================================================================
  RESUMEN FINAL: 35 de 35 pruebas exitosas.
================================================================================
```

---

## Consideraciones de diseño y análisis de pruebas

### Parte 1.2 (`Envio` --- `probarEnvio`)
- **a)** ¿En qué línea(s) de `probarEnvio()` se invoca por segunda vez `marcarEntregado()` sobre un mismo envío?
  > En la linea 67
- **b)** ¿Por qué debe verificarse que esa segunda llamada devuelva `false`?
  > Porque de lo contrario el mismo paquete podría entregarse muchas veces.

### Parte 1.3 (`EnvioOrdinario` --- `probarEnvioOrdinario`)
Un compañero propone evitar la llamada a `super` escribiendo `return getTarifaBase() * 0.85;` cuando se entregue en sucursal:
- **a)** ¿Qué valor exacto devolvería esa propuesta para `e1` en lugar de `85.0`?
  > Regresaría 34, porque multiplica la tarifa base (40) por .85 sin tener en cuenta el peso del Envío.
- **b)** ¿En qué línea(s) de `probarEnvioOrdinario()` se detectaría el fallo?
  > En la línea 88.
- **c)** Considerando las validaciones de `Envio`, ¿podría existir algún envío válido donde esa fórmula errónea coincida con el costo real? Justifica brevemente.
  > No, ya que el peso en kilogramos tendría que ser cero. Esto lo sabemos porque buscamos $x$ (tarifa base) y $y$ (peso en kilogramos) que satisfagan la ecuación $(x + (y \cdot 12)) \times 0.85 = x \times 0.85$. Resolviendo para $y$, tenemos que esta es igual a 0.

### Parte 1.4 (`EnvioExpress` --- `probarEnvioExpress`)
- **a)** ¿En qué línea(s) de `probarEnvioExpress()` se intenta asegurar el paquete que rebasa los `25.0 kg`?
  > En la 126
- **b)** ¿Por qué conviene verificar tanto el retorno booleano de `activarSeguroFragil(true)` como que `calcularCosto()` permanezca sin cargo extra?
  > Porque puede ser que nuestro método para después desactivar el seguro de fragilidad no funcione, y se quede el precio incrementado.

### Parte 1.5 (`EnvioInternacional` --- Consideraciones de diseño)
Explica tus decisiones para modelar los paquetes internacionales: ¿utilizaste herencia (y respecto a qué clase) o no, y por qué?, ¿qué datos adicionales incluiste y qué reglas particulares definiste para considerar válido el estado de un objeto?
> Para mi implementación utilicé herencia respecto a la clase Envio. Utilicé solo dos nuevos atributos para esta clase hija: uno llamado destino que utiliza los [códigos alfanuméricos ISO de cada país](https://es.wikipedia.org/wiki/ISO_3166-1_alfa-2) y un atributo llamado `nafta`, que deduce, si el destino del Envio es Estados Unidos o Canada, si el destino es parte del acuerdo postal norteamericano, que permite que envios y cartas lleguen sin costo a estos países.

### Parte 2.2 (`CentroMensajeria` --- `probarCentroMensajeria`)
Supón que en `asegurarExpressPendientes()` alguien convierte directamente cada elemento no nulo con `(EnvioExpress) envios[i]` sin verificar antes su tipo:
- **a)** ¿Ese cambio provocaría un error de compilación o de ejecución al correr `probarCentroMensajeria()`?
  > De ejecución, en concreto, da un error del tipo ClassCastException.
- **b)** ¿En qué elemento del arreglo de prueba fallaría?
  > Con lote[0], ya que e1 es Envio pero no es EnvioExpress
- **c)** ¿Por qué en `calcularTotalEnvios()` no se necesita usar `instanceof` ni hacer una conversión (*cast*)?
  > Porque, por diseño, cada elemento del arreglo es un Envio, y durante la implementación de las diferentes subclases de Envio nos aseguramos de que cada una tuviera su forma de calcular su costo. Desde el punto de vista de la clase CentroMensajeria, confiamos cómo es que cada Envio calcula su costo, y le exigimos que lo haga conforme lo necesitamos, además, el método se llama igual para todas las subclases.

### Parte 3.3 (`UnidadReparto` --- Experimento de error con clase abstracta)
- **a)** ¿Por qué conviene declarar `UnidadReparto` como `abstract` y qué implicaría en el dominio si se dejara como una clase concreta?
  > Si fuera una clase concreta, tendríamos que crear un nuevo ejemplar siempre, haciendo cosas como `UnidadReparto unidad = new MotoReparto("clave", "conductor", 8);` y hacer esto, a su vez, nos forzaría a realizar casting entre clases para poder acceder a los métodos de nuestra clase. Eso es demasiado problemático y se presta a los tipos de errores típicos que ocurren entre la silla y la máquina.
- **b)** Reporte del experimento intentando crear directamente `new UnidadReparto(...)` en `PruebaMensajeria.java` *(recuerda dejar comentada la instrucción en el código antes de entregar)*:
  - **Tipo de error:** [Compilación / Ejecución]
  - **Código propuesto:**
    ```java
    // UnidadReparto unidadExperimento = new UnidadReparto("clave", "conductor");
    ```
  - **Mensaje mostrado en consola:**
    ```text
    src/PruebaMensajeria.java:182: error: UnidadReparto is abstract; cannot be instantiated
            UnidadReparto unidadExperimento = new UnidadReparto("clave", "conductor");
                                              ^
    1 error
    ```

### Parte 4.1 (`Imprimible` --- `probarImprimibles`)
- **a)** ¿Qué tipos de objetos del sistema se pueden agregar en un arreglo de tipo `Imprimible[]`?
  > Todos los que tengan `implements Imprimible` en su firma de clase. De hecho, ¡fue por fin que entendí cómo funciona Java con esta práctica y esta pregunta! No sé si alguien que califique esta práctica va a leer esto, pero me emociona tanto que lo pongo aquí de todos modos. Mi vagaje de cómo hacer programas que abstraen y generan nuevos procesos venía informada de dos fuentes: Python y Scheme. Scheme, al ser extremadamente permisivo en lo que se puede hacer, me dejó la impresión de que las funciones, estados, y abstracciones metalingüísticas podían ser todas ciudadadanas de primera clase en todos los lenguajes. Pero esto no es así:
  > En Java, los únicos datos que son de primera clase son los datos primitivos y los **objetos**, ni siquiera las **clases** disfrutan ese privilegio. Por eso es que un arreglo puede contener arreglos pero no métodos, que era algo que me conflictuaba mucho, y por eso un arreglo puede contener muchos objetos de diferentes tipos --mientras estos objetos implementen una interfaz-- porque lo que une al objeto arreglo es un tipo de dato de primera clase.
- **b)** ¿En qué método y línea(s) de `PruebaMensajeria.java` se prueba esto?
  > En la linea 215, cuando se crea un arreglo con objetos de clases diferentes.
- **c)** Si dentro de `imprimirFichas(Imprimible[] elementos)` alguien escribiera `elementos[i].calcularCosto()` argumentando que en el arreglo hay envíos, ¿qué ocurriría al compilar y por qué?
  > Da un error de compilación, en concreto el error `cannot find symbol calcularCosto()` en la ubicación `Imprimible` esto es porque lo único que une a todo nuestro arreglo es que implementa una interfaz, que contiene un método. Sin embargo, esta interfaz no contiene en ninguna parte algún método llamado `calcularCosto()`

---

## Comentarios adicionales

Agrega aquí cualquier observación sobre el desarrollo de la práctica (decisiones de diseño en `EnvioInternacional` o `Asegurable`, dificultades encontradas, etc.).
> Creo que, al ser esta la última práctica que realizaremos en el semestre, sería lo mínimo desarrollar aunque sea un pequeño ensayo sobre mi experiencia no solo con esta práctica, sino con todas en general.
> Primero, sobre esta práctica: me resultó extremadamente tediosa de realizar, hay que realizar muy pocas decisiones de diseño e implementación, lo cual podría dar una amplia oportunidad a que la estudiante descubriera por su propia cuenta cómo tiene que realizar el requerimiento que se le exige dentro de los confines de un proyecto ya desarrollado. Pero esto no pasa, por el contrario, tenemos una colección muy grande de instrucciones mínimas o fácilmente ajustables. Entiendo perfectamente que este enfoque sería muy aprovechable por aprendiendos que se encuentren rezagados en el curso o que arrastren un déficit de entendimiento conceptual, es --al mismo tiempo-- un enfoque gerencial, que he encontrado en el área de sistemas. Hace sentido entonces que se siga una receta así para la práctica final, que asume de la alumna un entendimiento íntimo de las abstracciones que está haciendo. Es fácil perderse en qué debe checar tu método `verificar` en primer lugar; y porque tienes métodos que se sobreescriben y devuelven tipos distintos de datos, en subclases distintas,  con múltiples interfaces al mismo tiempo, sería perfectamente normal que alguien se sienta abrumado. Por eso esta práctica es en realidad una rutina de tareas triviales. Porque se prioriza que la programadora novata no se pierda y que pueda retomar el entendimiento conceptual y sagacidad técnica que pudo haber perdido hace un par de sesiones.
> En este sentido, la práctica es genial, pues en ningún momento tuve ninguna confusión sobre lo que estaba haciendo mi código, ni me revolví en cómo un proceso engendra al siguiente. Cada sección y subsección es fácil, entretenida y construye a la siguiente. Pero es por esto mismo que, al final, solo terminé cansado y con una desahuciante noción de que no había aprendido nada de sustancia. Harold Abelson lo expresó magníficamente cuando dijo que un programa es un *patrón* de reglas que dirigen a un proceso computacional, un proceso computacional --por su parte-- manipula datos. Una programadora es por lo tanto deficiente o plenamente inútil cuando no puede conjurar, o no entiende la forma en la que conjura, los procesos que manipulan sus datos. Y creo que es esto lo que pasa con esta práctica, en afán de minimizar los objetos y procedimientos que tenemos que mantener como carga mental mientras resolvemos un problema, se evapora también la posibilidad de observar cómo nuestras abstracciones ganan sofisticación y generalidad. El resultado es un programa que, en totalidad, se siente disjunto.
>
> Después, sobre las prácticas en general y la dinámica de prácticas de laboratorio: si parezco intransigente hacia el estado de esta práctica es porque, con muy pocas excepciones, disfruté muchísimo la dinámica del laboratorio. Inmediatamente por el contenido y posteriormente por las maravillosas personas que manejaron esta experiencia por casi cuatro meses.
> Es impresionante lo que el profesor en particular logró con su interpretación del temario. En el papel, el currículo oficial exige que alumnos de diferentes contextos --incluyendo aquellos que nunca han programado-- sean forzados a entender la programación orientada a objetos como una solución a la algarabía de la programación procedimental... y todo esto mientras también justifican ideas que deberían de ser generales a **cualquier** práctica programacional, en el paradigma y nivel que sea. Sin embargo, con el final de los contenidos firmemente en el horizonte, puedo decir que me siento satisfecha habiendo entendido los cuatro pilares de la programación orientada a objetos, la forma en la que interactúan y sobre todo la forma en la que crean programas generales y poderosos. Las prácticas llevan entonces la sagacidad técnica para ejecutar esas ideas a un nuevo plano, con cada programa nuevo que hacíamos sintiéndose como una solución perfectamente justificada a los problemas y deficiencias de lo hecho anteriormente. Sutilmente, también aprendimos sobre la importancia de la modularidad, independencia y reusabilidad. Nuestros métodos también estaban particularmente incentivados a no tener efectos secundarios y a tomar una sola cosa devolviendo solo una cosa. Ciertas de estas lecciones que fueron introducidas de manera subrepticia, no a través de la teoría sino a través de la elaboración de las prácticas, también me ayudaron a construir mejores proyectos en otros contextos. Finalmente, un epitafio a las prácticas de laboratorio no estaría completo sin aplaudir la labor jovial del ayudante, con su displicente entusiasmo y su cándida transparencia. Aminoró sustancialmente mis dudas al entrar en esta carrera y sé que realizó una tarea emocional inmensa para muchas personas en el grupo. Espero que no esté muy ocupado para que pueda leer esto.
