/**
 * Clase que modela un envio hacia otro pais
 */
public class EnvioInternacional extends Envio implements Asegurable {
	/**
	 * Codigo ISO del pais a donde va
	 */
	private String destino;
	/**
	 * Valor booleano del acuerdo postal nafta
	 */
	private boolean nafta;

	/**
	 * Constructor de la clase, solo utiliza un nuevo parametro
	 * @param destino dos letras, si esto falla regresa por defecto a Estados Unidos
	 */
	public EnvioInternacional (String codigo, double pesoKg, double tarifaBase, String destino) {
		super(codigo, pesoKg, tarifaBase);
		this.destino = (destino.length() == 2) ? destino : "US";
		this.nafta = (destino.equals("US") || destino.equals("CA")) ? true : false;
	}
	
	/**
	 * Getter de tu destino
	 * @returns destino
	 */
	public String getDestino () {
		return destino;
	}
	/**
	 * Getter nafta
	 * @returns valor booleano que indica si el pais esta en el tlcan
	 */
	public boolean isNafta () {
		return nafta;
	}

	/**
	 * Metodo para calcular costo
	 * @returns un incremento del 5% si esta en el tlcan, 30% si no.
	 */
	@Override
	public double calcularCosto () {
		if (isNafta()) {
			return super.calcularCosto() * 1.05;
		} else {
			return super.calcularCosto() * 1.30;
		}
	}

	/**
	 * Metodo para visualizar los detalles en una string
	 * @returns lo mismo que el metodo de la superclase
	 */
	@Override
	public String toString () {
		String s = "";
		s += "[Internacional] \n" + super.toString();
		return s;
	}

	/**
	 * Calcular el seguro del envio por si le pasa algo
	 * @return 7000 si es dentro del TLCAN, 14000 de caso contrario
	 */
	@Override
	public double calcularMontoCobertura () {
		return (!this.isNafta()) ? 14000 : 7000 ;
	}
}
