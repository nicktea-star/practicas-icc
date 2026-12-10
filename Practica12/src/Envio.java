/**
 * Modela un envio postal base del sistema de mensajeria.
 *
 * @author Hugo Tonatiuh Carrillo Bonilla
 * @version 2.0
 */
public class Envio implements Imprimible {

	/**
	 * Codigo alfanumérico del envío
	 */
	private String codigo;
	/**
	 * Peso en kilogramos del paquete (se pueden introducir numeros decimales)
	 */
	private double pesoKg;
	/**
	 * Tarifa que se aplicara antes de cualquier cambio al paquete.
	 */
	private double tarifaBase;
	/**
	 * Valor binario que indica si el Envio ya llegó a su destino
	 */
	private boolean entregado;

	/**
	 * Constructor de un paquete para envio. Por defecto entregado es falso
	 * @param codigo Codigo alfanumerico unico asignado
	 * @param pesoKg Peso en kilogramos (se pueden usar decimales)
	 * @param tarifaBase Tarifa que se aplicara antes de cualquier cambio al paquete.
	 */
	public Envio (String codigo, double pesoKg, double tarifaBase) {
		this.codigo = (codigo.length() > 0) ? codigo : "Envio-01" ;
		this.pesoKg = (pesoKg > 0) ? pesoKg : 1.0 ;
		this.tarifaBase = (tarifaBase >= 0) ? tarifaBase : 0.0 ;
		this.entregado = false;
	}

	/**
	 * Metodo para obtener el codigo alfanumerico del envio
	 */
	public String getCodigo() { return codigo;}
	/**
	 * Metodo para obtener el peso en kilogramos del envio
	 */
	public double getPesoKg() { return pesoKg;}
	/**
	 * Metodo para obtener la tarifa base del envio
	 */
	public double getTarifaBase() { return tarifaBase;}
	/**
	 * Metodo para obtener el estatus de entrega del envio
	 */
	public boolean isEntregado() { return entregado;}
	
	/**
	 * Metodo que cambia el estatus de entrega del envio
	 * @return true si se pudo realizar el cambio, false en caso contrario
	 */
	public boolean marcarEntregado () {
		if (entregado == false) {
			entregado = true;
			return true;
		} else {
			return false;
		}
	}

	/**
	 * Metodo para analizar todos los detalles de un envio en una String
	 */
	public String toString() {
		String s = "";
		s += "Codigo del paquete: " + codigo + "\n";
		s += "Peso en kilogramos: " + pesoKg + "\n";
		s += "Tarifa base: " + tarifaBase + "\n";
		s += "Estatus de entrega: " + entregado;
		return s;
	}

	/**
	 * Metodo que calcula el costo del envio para el consumidor
	 */
	public double calcularCosto() {
		return tarifaBase + (pesoKg * 12.0);
	}

	/**
	 * Metodo para mostrar los datos del paquete
	*/
	@Override
	public String generarFicha() {
	return "[FICHA UNIDAD] Envio " + this.getCodigo()
		+ " | Peso en Kg: " + this.getPesoKg()
		+ " | Tarifa base: " + this.getTarifaBase()
		+ " | Entregado : " + this.isEntregado();
	}
}
