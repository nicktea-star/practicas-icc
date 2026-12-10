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

    // CONSTRUCTORES Y METODOS
    // Requerimiento 2.1:
    // - Constructor CentroMensajeria(String nombreSucursal, Envio[] envios).
    // - calcularTotalEnvios() sumando el costo de todos los envios no nulos.
	public CentroMensajeria (String nombreSucursal, Envio[] envios) {
		this.nombreSucursal = nombreSucursal;
		this.envios = envios;
	}
	
	public double calcularTotalEnvios() {
		double suma = 0;
		for (int i = 0; i < envios.length; i++) {
			suma += (envios[i] != null) ? envios[i].calcularCosto() : 0;
		}
		return suma;
	}
    // Requerimiento 2.2:
    // - asegurarExpressPendientes() activando el seguro fragil en los envios
    //   urgentes pendientes que cumplan la politica de peso y devolviendo el total
    //   asegurado.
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
}
