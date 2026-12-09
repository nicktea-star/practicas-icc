/**
 * Modela una ruta de reparto encapsulando su clave, ciudad destino y un arreglo
 * con las cargas diarias registradas en kilogramos.
 *
 * @author Hugo Tonatiuh Carrillo Bonilla
 * @version 2.0
 */
public class RutaReparto {

    // ATRIBUTOS
	private String clave;
	private String destino;
	private double[] cargasDiarias;


	/**
	 * Constructor general de una ruta de reparto
	 */
	RutaReparto (String clave, String destino, double[] cargasDiarias) {
		this.clave = (clave.length() > 0) ? clave : "Ruta-0A" ;
		this.destino = (destino.length() > 0) ? destino : "Centro de Carga" ;
		this.cargasDiarias = (cargasDiarias != null && cargasDiarias.length > 0) ? cargasDiarias : new double[5] ;
	}

	public String getClave() {
		return clave;
	}

	public String getDestino() {
		return destino;
	}

	public double getPesoDia(Dia dia) {
		if (dia != null && dia.ordinal() <= cargasDiarias.length) {
			return cargasDiarias[dia.ordinal()];
		}
		return 0.0; }

	public double cargaTotalSemanal() {
		return AnalisisCarga.totalFila(cargasDiarias);
	}

	public double promedioDiario() {
		return AnalisisCarga.promedioArreglo(cargasDiarias);
	}

    // Requerimiento 2.3: 
    // Metodo para generar una cadena (String) que incluya clave, destino y total
    // semanal (por ejemplo: "Ruta-0, destino: Monterrey, total carga: 62.0").
	public String toString() {
		String s = "";
		s += clave + ", ";
		s  += "destino: " + destino +", ";
		s += "total carga: " + cargaTotalSemanal() + ".";
		return s;
	}
}
