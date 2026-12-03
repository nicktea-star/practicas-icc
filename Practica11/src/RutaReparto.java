/**
 * Modela una ruta de reparto encapsulando su clave, ciudad destino y un arreglo
 * con las cargas diarias registradas en kilogramos.
 *
 * @author [Tu Nombre]
 * @version 1.0
 */
public class RutaReparto {

    // ATRIBUTOS
	private String clave;
	private String destino;
	private double[] cargasDiarias;


    // CONSTRUCTORES Y METODOS
    // Requerimiento 2.1: 
    // Constructor que recibe clave, destino y arreglo double[] de cargas,
    // Agrega los metodos de consulta para los atributos 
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
		return 0.0;
	}

    // Requerimiento 2.2: 
    // Metodo que regresa la carga total semanal de la ruta y metodo que
    // regresa su promedio diario reutilizando AnalisisCarga.

    // Requerimiento 2.3: 
    // Metodo para generar una cadena (String) que incluya clave, destino y total
    // semanal (por ejemplo: "Ruta-0, destino: Monterrey, total carga: 62.0").
}
