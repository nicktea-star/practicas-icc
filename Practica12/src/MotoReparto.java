/**
 * Modela una motocicleta de reparto perteneciente a la flota ligera de la empresa.
 *
 * @author Hugo Tonatiuh Carrillo Bonilla
 * @version 2.0
 */
public class MotoReparto extends UnidadReparto {

	private int cilindradaCc;

	public MotoReparto (String claveUnidad, String conductor, int cilindradaCc) {
		super(claveUnidad, conductor);
		this.cilindradaCc = (cilindradaCc >= 50.0) ? cilindradaCc : 125;
	}
	
	public int getCilindradaCc () {
		return this.cilindradaCc;
	}

	public double calcularCostoRuta(double km) {
		if (km <= 0) {
		    return 0.0;
		} else if (km <= 15) {
			return km * 3.5;
		} else {
			return 25.0 + (km * 3.5);
		}
	}



	/**
	 * Metodo para mostrar los datos de la unidad
	*/
	@Override
	public String generarFicha() {
	return "[FICHA UNIDAD] Moto " + this.getClaveUnidad()
		+ " | Conductor: " + this.getConductor();
	}
}
