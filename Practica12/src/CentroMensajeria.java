/**
 * Modela una sucursal del centro de mensajeria que administra un conjunto de
 * envios registrados e imprime fichas de resumen.
 *
 * @author Hugo Tonatiuh Carrillo Bonilla
 * @version 2.0
 */
public class CentroMensajeria {

    private String nombreSucursal;
    private Envio[] envios;

	/**
	 * Constructor de la clase con:
	 * @param nombreSucursal un nombre
	 * @param envios una lista de objetos tipo Envio
	 */
	public CentroMensajeria (String nombreSucursal, Envio[] envios) {
		this.nombreSucursal = nombreSucursal;
		this.envios = envios;
	}
	
	/**
	 * Un metodo que regresa los costos de todos los envios
	 * @return un double con la suma de los costos de todos los envios del centro de mensajeria
	 */
	public double calcularTotalEnvios() {
		double suma = 0;
		for (int i = 0; i < envios.length; i++) {
			suma += (envios[i] != null) ? envios[i].calcularCosto() : 0;
		}
		return suma;
	}

	/**
	 * Un metodo que itera sobre los envios en el centro de mensajeria
	 * si son express y no han sido entregados, les activa automaticamente
	 * el seguro por fragilidad si es posible
	 * @returns el numero de envios a los que fue necesario (y posible) activar el seguro
	 */
	public int asegurarExpressPendientes() {
		int activados = 0;
		for (int i = 0; i < envios.length; i++) {
			if (envios[i] instanceof EnvioExpress && !(envios[i].isEntregado())) {
				((EnvioExpress) envios[i]).activarSeguroFragil(true);
				activados += (((EnvioExpress) envios[i]).activarSeguroFragil(true)) ? 1 : 0 ;
			}
		}
		return activados;
	}

    // Requerimiento 4.1:
    // - imprimirFichas(Imprimible[] elementos) mostrando la sucursal, imprimiendo
    //   la ficha de cada elemento no nulo y devolviendo cuantas fichas se imprimieron.
	public int imprimirFichas (Imprimible[] elementos) {
		System.out.println("Nombre de la sucursal: " + nombreSucursal + "\n");
		int fichas = 0;
		for (int i = 0; i < elementos.length; i++) {
			if (elementos[i] != null) {
				System.out.println(elementos[i].generarFicha());
				fichas++;
			}
		}
		return fichas;
	}
}
