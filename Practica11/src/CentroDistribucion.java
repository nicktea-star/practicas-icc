/**
 * Administra un conjunto de rutas de reparto construidas a partir de arreglos
 * paralelos de claves y destinos junto con una matriz de cargas diarias.
 *
 * @author [Tu Nombre]
 * @version 1.0
 */
public class CentroDistribucion {

    // ATRIBUTOS
    // Declara aqui los atributos necesarios para representar 
    // al centro y sus rutas.
	
	private String nombre;
	private RutaReparto[] rutas;
	// private String[] claves;
	// private String[] destinos;
	// private double[][] cargas;

	

    // CONSTRUCTORES Y METODOS
    // Requerimiento 2.4: 
    // Constructor que recibe el nombre del centro, el arreglo de claves,
    // el arreglo de destinos y la matriz de cargas, 
    // y construye cada ruta considerando los mismos indices; 
    // Agrega los metodos de consutla para los atributos de tu clase
	public CentroDistribucion (String nombre, String[] claves, String[] destinos, double[][] cargas) {
		this.nombre = (nombre.length() > 0) ? nombre : "Centro de distribución";
		this.rutas = new RutaReparto[claves.length];
		for (int i = 0; i < claves.length; i++) {
			rutas[i] = new RutaReparto(claves[i], destinos[i], cargas[i]);
		}
	}

	public String getNombre(){
		return nombre;
	}

	public int getCantidadDeRutas(){
		return rutas.length;
	}

	public RutaReparto getRutaRepartoIndice(int indice){
		if (indice < (rutas.length - rutas.length) || rutas.length <= indice) {
			return null;
		} else {
			return rutas[indice];
		}
	}

    // Requerimiento 2.5: 
    // Metodo que recibe una clave (String), busca la ruta correspondiente
    // y regresa su indice (o -1 si no existe).
	public int buscarRuta(String nombre) {
		for (int i = 0; i < rutas.length; i++ ) {
			if (rutas[i].getClave() == nombre) {
				return i;
			}
		}
		return -1;
	}

    // Requerimiento 2.6: 
    // Metodo que recibe un Dia y regresa la suma de ese dia en todas las rutas,
    // y metodo que regresa el objeto RutaReparto con mayor carga semanal.
	public double sumaDia (Dia dia) {
		double suma = 0;
		for (int i = 0; i < rutas.length; i++ ) {
			suma += rutas[i].getPesoDia(dia);
		}
		return suma;
	}

	public RutaReparto rutaConMayorCarga () {
		double max = 0;
		RutaReparto rutaMayorCarga = null;
		for (int i = 0; i < rutas.length; i++ ) {
			if (rutas[i].cargaTotalSemanal() > max) {
				max = rutas[i].cargaTotalSemanal();
				rutaMayorCarga = rutas[i];
			}
		}
		return rutaMayorCarga;
	}

	public RutaReparto[] rankingRutas () {
		RutaReparto[] clonRutas = rutas.clone();
		int len = clonRutas.length - 1;
		for (int i = 0; i < len; i++) {
			for (int j = 0; j < len; j++) {
				if (clonRutas[j].cargaTotalSemanal() < clonRutas[j + 1].cargaTotalSemanal()) {
					RutaReparto temp = clonRutas[j];
					clonRutas[j] = clonRutas[j+1];
					clonRutas[j+1] = temp;
				}
			}
		}
		return clonRutas;
	}
    
}
