import java.util.Arrays;
/**
 * Pruebas para las clases: Dia, AnalisisCarga, RutaReparto y
 * CentroDistribucion. 
 *
 * @author [Tu Nombre]
 * @version 1.0
 */
public class PruebaDistribucion {

    
    private static int pruebasExitosas = 0;
    private static int totalPruebas = 0;

    /**
     * Ejecuta las verificaciones de las Partes 1, 2 y 4, ademas de tu prueba propia.
     *
     * @param args Argumentos de linea de comandos.
     */
    public static void main(String[] args) {
        /* 
         * Completa cada bloque usando el metodo auxiliar verificar(...)
         *  conforme avances en la implementacion de cada inciso.
        */
        System.out.println("================================================================================");
        System.out.println("  ICC 2027-1 | VERIFICACION DE PRUEBAS: CENTRO DE DISTRIBUCION (PRACTICA 11)");
        System.out.println("================================================================================\n");

        // ---------------------------------------------------------------------
        // PARTE 1: ANALISIS TABULAR DE CARGAS (MATRIZ 2D Y ENUM DIA)
        // ---------------------------------------------------------------------
        System.out.println(">>> 1. PROBANDO ANALISIS TABULAR DE CARGAS (MATRIZ 2D):");
        double[][] cargas = {
            { 10.5, 12.0, 14.5, 11.5, 13.5 }, // Ruta-0: Suma = 62.0, Prom = 12.4
            { 20.5, 18.0, 22.5, 19.5, 21.5 }, // Ruta-1: Suma = 102.0, Prom = 20.4
            {  8.5,  9.0, 10.5, 11.5, 12.5 }  // Ruta-2: Suma = 52.0, Prom = 10.4
        };

        // Ejemplo de prueba para Parte 1:
        double promR1 = AnalisisCarga.promedioArreglo(cargas[1]) ;
        double promR0 = AnalisisCarga.promedioArreglo(cargas[0]) ;
        verificar("[1.1a] Promedio de Ruta-1 == 20.4", Math.abs(promR1 - 20.4) < 1e-9, "Obtenido: " + promR1);
        verificar("[1.1a] Promedio de Ruta-0 == 12.4", Math.abs(promR0 - 12.4) < 1e-9, "Obtenido: " + promR0);
        verificar("[1.1b] Promedio ante null == 0.0.", AnalisisCarga.promedioArreglo(null) == 0.0, "Obtenido: " + AnalisisCarga.promedioArreglo(null));
        double[] arregloVacio = {};
        verificar("[1.1b] Promedio ante arreglo vacio == 0.0.", AnalisisCarga.promedioArreglo(arregloVacio) == 0.0, "Obtenido: " + AnalisisCarga.promedioArreglo(arregloVacio));
        double[] promCargas = AnalisisCarga.promedioMatriz(cargas);
        double[] arregloObjetivo = { 12.4, 20.4, 10.4 };
        verificar("[1.2]  Arreglo de promedios por fila == { 12.4, 20.4, 10.4 }.", Arrays.equals(promCargas, arregloObjetivo), "Obtenido: " + promCargas);
        verificar("[1.3a] Total de Dia.MARTES == 39.0. ", AnalisisCarga.totalDia(cargas, Dia.MARTES) == 39.0, "Obtenido: " + AnalisisCarga.totalDia(cargas, Dia.MARTES));
        verificar("[1.3a] Total de Dia.MIERCOLES == 47.5. ", AnalisisCarga.totalDia(cargas, Dia.MIERCOLES) == 47.5, "Obtenido: " + AnalisisCarga.totalDia(cargas, Dia.MIERCOLES));
        verificar("[1.3b] Total del dia ante dia null == 0.0.", AnalisisCarga.totalDia(cargas, null) == 0.0, "Obtenido: " + AnalisisCarga.totalDia(cargas, null));
        verificar("[1.3b] Total del dia ante matriz null == 0.0.", AnalisisCarga.totalDia(null, Dia.LUNES) == 0.0, "Obtenido: " + AnalisisCarga.totalDia(null, Dia.LUNES));
        verificar("[1.4]  Indice de ruta con mayor carga semanal == 1 .", AnalisisCarga.rutaMayor(cargas) == 1, "Obtenido: " + AnalisisCarga.rutaMayor(cargas));
        verificar("[1.4]  Indice de ruta con mayor carga semanal == -1 si null.", AnalisisCarga.rutaMayor(null) == -1, "Obtenido: " + AnalisisCarga.rutaMayor(null));

        // ---------------------------------------------------------------------
        // PARTE 2.A: RUTAREPARTO (OBJETO PARA UNA FILA)
        // ---------------------------------------------------------------------
        System.out.println("\n>>> 2. PROBANDO RUTAREPARTO (OBJETO PARA UNA FILA):");

        // Ejemplo de prueba para Parte 2.A:
        RutaReparto ruta0 = new RutaReparto("Ruta-0", "Monterrey", cargas[0]);
        verificar("[2.1a] Clave == \"Ruta-0\"", ruta0.getClave() == "Ruta-0","");
        verificar("[2.1a] Destino == \"Monterrey\"", ruta0.getDestino() == "Monterrey","Obtenido: " + ruta0.getDestino());
        verificar("[2.1b] Peso de Dia.LUNES == 10.5", ruta0.getPesoDia(Dia.LUNES) == 10.5 ,"Obtenido: "  );
        verificar("[2.1b] Peso de Dia.MIERCOLES == 14.5", ruta0.getPesoDia(Dia.MIERCOLES) == 14.5 ,"Obtenido: "  );
        verificar("[2.1b] Peso de null == 0.0.", ruta0.getPesoDia(null) == 0.0 ,"Obtenido: "  );
        verificar("[2.2a] Carga total semanal de ruta0 == 62.0.", ruta0.cargaTotalSemanal() == 62.0, "");
        verificar("[2.2b] Promedio diario de ruta0 == 12.4.", ruta0.promedioDiario() == 12.4, "Obtenido: " + ruta0.promedioDiario());
        boolean metodoToString = ruta0.toString().contains("Ruta-0") &&
                                 ruta0.toString().contains("Monterrey") &&
                                 ruta0.toString().contains("62.0");
        verificar("[2.3]  toString() de ruta0 contiene \"Ruta-0\", \"Monterrey\" y \"62.0\"", metodoToString,"");

        // ---------------------------------------------------------------------
        // PARTE 2.B: CENTRODISTRIBUCION (TRANSFORMANDO TABLAS A OBJETOS)
        // ---------------------------------------------------------------------
        System.out.println("\n>>> 3. PROBANDO CENTRODISTRIBUCION (TRANSFORMANDO TABLAS A OBJETOS):");
        String[] claves = { "Ruta-0", "Ruta-1", "Ruta-2" };
        String[] destinos = { "Monterrey", "Guadalajara", "Oaxaca" };

        // Ejemplo de prueba para Parte 2.B:
        CentroDistribucion centro = new CentroDistribucion("Centro Sur", claves, destinos, cargas);
        verificar("[2.4a] Cantidad de rutas == 3 .", centro.getCantidadDeRutas() == 3,"");
        verificar("[2.4a] Obtener la RutaReparto del indice 1 tiene destino \"Guadalajara\".", centro.getRutaRepartoIndice(1).getDestino() == "Guadalajara","");
        verificar("[2.4b] Obtener la RutaReparto con indice fuera de rango (10) devuelve null.",centro.getRutaRepartoIndice(10) == null,"");
        verificar("[2.4b] Obtener la RutaReparto con indice fuera de rango (-1) devuelve null.",centro.getRutaRepartoIndice(-1) == null,"");
        verificar("[2.5]  Buscar \"Ruta-1\" devuelve indice 1.", centro.buscarRuta("Ruta-1") == 1, "");
        verificar("[2.5]  Buscar \"Ruta-9\" devuelve -1.", centro.buscarRuta("Ruta-9") == -1, "");
        verificar("[2.6a] Total del centro para Dia.MARTES == 39.0", centro.sumaDia(Dia.MARTES) == 39.0,"");
        verificar("[2.6a] Total del centro para Dia.MIERCOLES == 47.5.", centro.sumaDia(Dia.MIERCOLES) == 47.5,"");
        verificar("[2.6b] La ruta con mayor carga semanal es el objeto cuya clave es \"Ruta-1\".",centro.rutaConMayorCarga().getClave() == "Ruta-1","");

        // [2.6b] La ruta con mayor carga semanal es el objeto cuya clave es "Ruta-1".

        // ---------------------------------------------------------------------
        // PARTE 4 (RETO): COPIA Y ORDENAMIENTO POR CARGA SEMANAL
        // ---------------------------------------------------------------------
        System.out.println("\n>>> 4. PROBANDO RETO (COPIA Y ORDENAMIENTO POR CARGA SEMANAL):");

        verificar("[4.1a] El arreglo devuelto tiene tamano 3.", centro.rankingRutas().length == 3,"");
        boolean pruebaOrdenamiento = centro.rankingRutas()[0].getClave() == "Ruta-1" &&
                                     centro.rankingRutas()[1].getClave() == "Ruta-0" &&
                                     centro.rankingRutas()[2].getClave() == "Ruta-2";

        boolean pruebaOrdenamientoOriginal = centro.getRutaRepartoIndice(0).getClave() == "Ruta-0" &&
                                             centro.getRutaRepartoIndice(1).getClave() == "Ruta-1" &&
                                             centro.getRutaRepartoIndice(2).getClave() == "Ruta-2";

        verificar("[4.1a] El arreglo devuelto queda ordenado: Ruta-1, Ruta-0, Ruta-2.", pruebaOrdenamiento,"");
        verificar("[4.1b] El arreglo interno del centro conserva su orden original: Ruta-0, Ruta-1, Ruta-2.", pruebaOrdenamientoOriginal,"");

        System.out.println("\n================================================================================");
        System.out.println("  RESUMEN FINAL: " + pruebasExitosas + " de " + totalPruebas + " pruebas exitosas.");
        System.out.println("================================================================================");

        // ---------------------------------------------------------------------
        // PRUEBA PERSONALIZADA (Parte 5.2):
        // Crea un CentroDistribucion con tu primer apellido y al menos 2 rutas propias,
        // imprime su resumen, el total de un dia y las rutas ordenadas por carga.
        // ---------------------------------------------------------------------
        double[][] misCargas = {
            {4.0, 8.9, 10.1},
            {7.4, 3.5, 2.6},
        };
        String[] misClaves = {"Ruta-00","Ruta-01"};
        String[] misDestinos = {"Tlalpan","Coyoacan"};
        CentroDistribucion miCentro = new CentroDistribucion("Carrillo", misClaves, misDestinos, misCargas);
        System.out.println(AnalisisCarga.totalDia(misCargas,Dia.LUNES));
        System.out.println("Rutas ordenadas por ruta semanal: ");
        for (int i = 0; i < miCentro.rankingRutas().length; i++) {
            System.out.println(miCentro.rankingRutas()[i].getClave());
        }
        System.out.println();
    }

    /**
     * Registra y reporta en consola el resultado de una verificacion.
     *
     * @param descripcion Que comportamiento se esta evaluando.
     * @param condicion Resultado booleano esperado ({@code true} si pasa la prueba).
     * @param detalle Informacion diagnostica a mostrar solo si falla.
     */
    private static void verificar(String descripcion, boolean condicion, String detalle) {
        totalPruebas++;
        if (condicion) {
            pruebasExitosas++;
            System.out.println("[OK]    " + descripcion);
        } else {
            System.out.println("[FALLO] " + descripcion
                    + (detalle.isEmpty() ? "" : " -> " + detalle));
        }
    }
}
