/**
 * Utilidad para analizar matrices bidimensionales de cargas semanales
 * despachadas por distintas rutas de reparto.
 *
 * @author [Tu Nombre]
 * @version 1.0
 */
public class AnalisisCarga {

    /*
    * Metodo que recibe un arreglo double[] y regresa su promedio aritmetico
    * (0.0 si el arreglo es null o esta vacio).
    */
    public static double promedioArreglo(double[] array) {
	double promedio = 0;
	if (array != null && array.length > 0) {
		for(int i = 0; i < array.length; i++){
			promedio += array[i];
		}
		promedio /= array.length;
		return promedio;
	} else {
		return 0.0;
	}
    }


    /*
    * Metodo que recibe una matriz double[][] y regresa un arreglo double[]
    * con el promedio de cada fila (o un arreglo vacio si es null).
    */
    public static double[] promedioMatriz(double[][] arrays) {
        double[] promedios = new double[arrays.length];
	for(int i = 0; i < arrays.length; i++){
	    promedios[i] = promedioArreglo(arrays[i]);
	}
	return promedios;
    }
	// Método auxiliar
    private static double totalColumna(double[][] matriz, int indice) {
		double suma = 0.0;
		for(int i = 0; i < matriz.length; i++){
			suma += matriz[i][indice];
		}
		return suma;
	}
    // Requerimiento 1.3: 
    // Metodo que recibe una matriz double[][] y un Dia, 
    // para regresar la suma de esa columna (0.0 si la matriz o
    // el dia son null, o si la columna esta fuera de rango).
    public static double totalDia(double[][] matriz, Dia dia) {
		if (dia != null && matriz != null) {
			int diaNumero = dia.ordinal();
			return totalColumna(matriz, diaNumero);
		} else {
			return 0.0;
		}
    }

	private static double totalFila(double[] array) {
		double suma = 0;
		for(int i = 0; i < array.length; i++){
			suma += array[i];
		}
		return suma;
	}
    // Requerimiento 1.4: 
    // Metodo que recibe una matriz double[][] y regresa el indice de la fila
    // con mayor carga semanal acumulada (-1 si es null o sin datos).
	public static int rutaMayor(double[][] matriz) {
		int index = -1;
		double max = 0;
		if (matriz != null && matriz.length > 0) {
			for(int i = 0; i < matriz.length; i++){
				if (totalFila(matriz[i]) > max) {
					max = totalFila(matriz[i]);
					index = i;
				}
			}
			return index;
		} else {
			return index;
		}
	}
}
