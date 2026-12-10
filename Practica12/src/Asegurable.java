/**
 * Contrato para los elementos del sistema que puedan ser asegurados
 * @author Hugo Tonatiuh Carrillo Bonilla
 * @version 2.0
 */
public interface Asegurable {
	/**
	 * Metodo del contrato para saber de cuanto es el seguro
	 * @return Monto del seguro
	 */
	double calcularMontoCobertura();
}
