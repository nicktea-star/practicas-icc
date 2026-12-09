/**
 * Modela un envio ordinario con plazo estimado en dias y posible descuento por
 * entrega en sucursal.
 *
 * @author Hugo Tonatiuh Carrillo Bonilla
 * @version 2.0
 */
public class EnvioOrdinario extends Envio {

	/**
	 * La cantidad de dias que tardara el envio en llegar
	 */
	private int diasEstimados;
	/**
	 * Valor booleano que revisa si la persona que recibe el paquete asiste a sucursal
	 */
	private boolean entregaEnSucursal;

    // CONSTRUCTORES Y METODOS
    // Requerimiento 1.3:
    // - Constructor EnvioOrdinario(String codigo, double pesoKg, double tarifaBase,
    //   int diasEstimados, boolean entregaEnSucursal).
    // - Metodos de consulta (getters) correspondientes.
    // - Sobrescritura de calcularCosto() (descuento del 15% en sucursal) y toString().
	public EnvioOrdinario(String codigo, double pesoKg, double tarifaBase, int diasEstimados, boolean entregaEnSucursal) {
		super(codigo, pesoKg, tarifaBase);
		this.diasEstimados = (diasEstimados >= 1) ? diasEstimados : 1 ;
		this.entregaEnSucursal = entregaEnSucursal;
	}

	public int getDiasEstimados() {return diasEstimados;}
	public boolean isEntregaEnSucursal() {return entregaEnSucursal;}
	
	@Override
	public double calcularCosto() {
		if (entregaEnSucursal) {
			return super.calcularCosto() * 0.85;
		} else {
			return super.calcularCosto();
		}
	}

	@Override
	public String toString() {
		String s = "";
		s += "[Ordinario] \n" + super.toString();
		return s;
	}
}
