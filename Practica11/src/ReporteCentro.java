/**
 * Programa de consola para procesar pesos diarios recibidos por linea de comandos.
 *
 * @author [Tu Nombre]
 * @version 1.0
 */
public class ReporteCentro {

    /**
     * Punto de entrada por linea de comandos.
     *
     * @param args Argumentos esperados: {@code <nombreCentro> <peso1> [peso2 ...]}.
     */
    public static void main(String[] args) {
        if (args.length >= 2) {
            String nombreCentro = args[0];
            double[] cargasCentro = new double[args.length - 1];
            for (int i = 0; i < cargasCentro.length; i++) {
                cargasCentro[i] = Double.parseDouble(args[i + 1]);
            }
            double promedioCentro = AnalisisCarga.promedioArreglo(cargasCentro);
            System.out.printf("Nombre del centro: %s %nDias recibidos: %d %nCarga total: %.2f %nPromedio diario: %.2f %n", nombreCentro, cargasCentro.length, AnalisisCarga.totalFila(cargasCentro), promedioCentro);
        } else {
            System.out.println("Este programa requiere dos o más argumentos para usarse.");
        }
    }
}
