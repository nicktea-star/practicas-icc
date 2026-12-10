# Práctica 12: Herencia, Polimorfismo, Clases Abstractas e Interfaces
**Introducción a las Ciencias de la Computación (Semestre 2027-1)**  
**Facultad de Ciencias, UNAM**

---

## Datos de entrega

> **Nota:** Esta práctica se puede trabajar en parejas o de manera individual. Si trabajas en pareja, registra también los datos de tu compañero(a) y recuerda que ambos deben subir su archivo `.zip` indicando el nombre de su compañero(a) en `@author` y en este archivo.

- **Nombre completo:** [Escribe aquí tu nombre completo]
- **Número de cuenta:** [Escribe aquí tu número de cuenta]
- **Correo institucional:** [tu_correo@ciencias.unam.mx]
- **Compañero(a) de equipo (si trabajaste en pareja):** [Nombre completo y número de cuenta, o "Trabajo individual"]

---

## Comandos para compilar, ejecutar y documentar

Ejecuta los siguientes comandos desde la terminal ubicado en la raíz de esta carpeta (`practica12/`):

### 1. Compilación
```bash
<Indicar comando>
```

### 2. Ejecución de pruebas (`PruebaMensajeria`)
```bash
<Indicar comando>
```

### 3. Generación de documentación Javadoc
*(Asegúrate de haber agregado comentarios Javadoc con `@param`, `@return` y `@author` antes de ejecutar el comando.)*
```bash
<Indicar comando>
```

---

## Evidencia de ejecución

Pega aquí la salida completa de `PruebaMensajeria` en terminal mostrando todas las verificaciones en `[OK]`:

```text
[Pega aquí la salida de tu terminal]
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
> [Escribe aquí tus comentarios]
