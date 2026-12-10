/**
 * Representa de forma abstracta una unidad de reparto de la flota operativa.
 *
 * @author Hugo Tonatiuh Carrillo Bonilla
 * @version 2.0
 */
public abstract class UnidadReparto implements Imprimible {

	private String claveUnidad;
	private String conductor;

	/**
	 * Constructor para toda unidad de reparto
	 * @param claveUnidad Codigo alfanumerico para identificar a la unidad
	 * @param conductor Nombre del conductor
	 */
	public UnidadReparto(String claveUnidad, String conductor) {
		this.claveUnidad = (claveUnidad != null && !claveUnidad.trim().isEmpty()) ? claveUnidad : "Unidad-01" ;
		this.conductor = (conductor != null && !claveUnidad.trim().isEmpty()) ? conductor : "Juan Perez" ;
	}

	/**
	* Devuelve la clave identificadora de la unidad.
	*
	* @return Clave de unidad.
	*/
	public String getClaveUnidad() {
		return this.claveUnidad;
	}

	/**
	* Devuelve el nombre del conductor asignado.
	*
	* @return Nombre del conductor.
	*/
	public String getConductor() {
		return this.conductor;
	}

	/**
	 * Metodo abstracto para calcular el costo de una ruta
	 * con una parametro
	 * @param km Kilometros de la ruta
	 */
	abstract double calcularCostoRuta (double km) ;
	

	/**
	 * Metodo estatico que calcula el costo total de todas las unidades
	 * @param flota Un arreglo con todas las unidades de reparto
	 * @param km La cantidad de kilometros que tienen que recorrer
	 * los elementos de la flota
	 */
	public static double calcularGastoFlota(UnidadReparto[] flota, double km) {
		double suma = 0;
		for (int i = 0; i < flota.length; i++) {
			suma += (flota[i] != null) ? flota[i].calcularCostoRuta(km) : 0 ;
		}
		return suma;
	}
    // Requerimiento 4.1:
    // - Integrar el contrato Imprimible para que las subclases lo hereden.
}
