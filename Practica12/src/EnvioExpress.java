/**
 * Modela un envio urgente con despacho prioritario y seguro opcional para
 * contenido fragil.
 *
 * @author Hugo Tonatiuh Carrillo Bonilla
 * @version 2.0
 */
public class EnvioExpress extends Envio implements Asegurable {

	/**
	 * Un valor booleano que indica si el paquete debe de ser tratado con especial cuidado
	 */
	private boolean seguroFragil;

	public boolean isSeguroFragil() {
		return seguroFragil;
	}

    // CONSTRUCTORES Y METODOS
    // Requerimiento 1.4:
    // - Constructor EnvioExpress(String codigo, double pesoKg, double tarifaBase).
    // - activarSeguroFragil(boolean activar) validando el limite de peso (25.0 kg)
    //   y metodo de consulta del seguro.
    // - Sobrescritura de calcularCosto() (+50.0 urgente, +30.0 si hay seguro) y toString().
	/**
	 * Constructor del envio, identico al de su superclase @link Envio
	 */
	public EnvioExpress (String codigo, double pesoKg, double tarifaBase) {
		super(codigo, pesoKg, tarifaBase);
		this.seguroFragil = false;
	}

	public boolean activarSeguroFragil (boolean activar) {
		if (activar) {
			if (getPesoKg() < 25.0) {
				seguroFragil = true;
				return true;
			} else {
				return false;
			}
		} else {
			seguroFragil = false;
			return true;
		}
	}

	@Override
	public double calcularCosto () {
		if (seguroFragil) {
			return super.calcularCosto() + 80.0;
		} else {
			return super.calcularCosto() + 50.0;
		}
	}

	@Override
	public String toString() {
		String s = "";
		s += "[Express] \n" + super.toString() + "\n";
		s += "¿Tiene seguro?: " + seguroFragil;
		return s;
	}

	/**
	 * Calcular el seguro del envio express por si le pasa algo
	 * @return 500 si no estaba asegurado, el seguro normal de lo contrario
	 */
	@Override
	public double calcularMontoCobertura () {
		return (this.isSeguroFragil()) ? 5000 : 0.0 ;
	}
}
