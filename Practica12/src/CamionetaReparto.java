/**
 * Modela una camioneta de reparto utilizada en la etapa inicial de operaciones
 * de la empresa.
 *
 * @author ICC 2027-1 - Facultad de Ciencias, UNAM
 * @version 2.0
 */
public class CamionetaReparto extends UnidadReparto implements Imprimible, Asegurable {

    /*
     *Esta clase sirve como referencia para la implementacion de Imprimible
     * (deberas eliminar aqui los atributos y metodos duplicados una vez que
     * herede de UnidadReparto, asi como agregar Asegurable)
     */

    /**
     * Construye una camioneta de reparto validando sus datos basicos.
     *
     * @param claveUnidad Identificador de la unidad.
     * @param conductor Nombre del conductor asignado.
     */
    public CamionetaReparto(String claveUnidad, String conductor) {
        super(claveUnidad, conductor);
    }

    /**
     * Devuelve la clave identificadora de la camioneta.
     *
     * @return Clave de unidad.
     */
    public String getClaveUnidad() {
        return super.getClaveUnidad();
    }

    /**
     * Devuelve el nombre del conductor asignado.
     *
     * @return Nombre del conductor.
     */
    public String getConductor() {
        return super.getConductor();
    }

    /**
     * Calcula el gasto operativo de recorrer una ruta con esta camioneta:
     * cuota fija de mantenimiento ($80.0) mas $6.0 por kilometro recorrido.
     *
     * @param km Distancia recorrida en kilometros.
     * @return Gasto operativo calculado, o {@code 0.0} si {@code km <= 0}.
     */
    public double calcularCostoRuta(double km) {
        if (km <= 0) {
            return 0.0;
        }
        return 80.0 + (km * 6.0);
    }

    /**
     * Genera la ficha de salida de la camioneta para impresion.
     *
     * @return Cadena con la ficha de la camioneta.
     */
    @Override
    public String generarFicha() {
        return "[FICHA UNIDAD] Camioneta " + this.getClaveUnidad()
                + " | Conductor: " + this.getConductor();
    }

    /**
     * Devuelve la representacion textual de la camioneta.
     *
     * @return Descripcion de la unidad.
     */
    @Override
    public String toString() {
        return "CamionetaReparto{clave=" + this.getClaveUnidad()
                + ", conductor=" + this.getConductor() + "}";
    }

	/**
	 * Calcular el seguro de la camioneta por si le pasa algo
	 * @return 120000
	 */
	@Override
	public double calcularMontoCobertura () {
		return 120000;
	}
}
