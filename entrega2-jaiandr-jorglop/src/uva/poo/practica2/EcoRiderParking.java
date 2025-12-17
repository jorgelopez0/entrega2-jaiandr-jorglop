package uva.poo.practica2;

import java.util.ArrayList;
import java.util.Objects;

import fabricante.externo.tarjetas.TarjetaMonedero;
import uva.poo.practica2.cargadores.Cargador;
import uva.poo.practica2.cargadores.CargadorRapido;
import uva.poo.practica2.cargadores.TipoCorriente;
import uva.poo.practica2.plazas.EstadoPlaza;
import uva.poo.practica2.plazas.Plaza;
import uva.poo.practica2.plazas.PlazaConCargador;
import uva.poo.practica2.plazas.PlazaSinCargador;
import uva.poo.practica2.vehiculos.Vehiculo;

/**
 *Representa un aparcamiento dentro de una ciudad
 * @author jaiandr, jorglop.
 **/
public class EcoRiderParking implements Cloneable{
	
	private String id;
	private String nombre;
	private String direccion;
	private Coordenadas coordenadas;
	private int bloqueExpansion;
	private ArrayList<Plaza> plazas;
	private double fianza;
	private double tasaAlquiler;
	
	/**
	 * Construye el parking en una localizacion especifica con un numero inicial de plazas
	 * @param id Identificador unico del aparcamiento en el sistema
	 * @param nombre Nombre descriptivo del aparcamiento
	 * @param direccion Direccion postal del aparcamiento
	 * @param coordenadas Posicion GPS (latitud y longitud) del aparcamiento
	 * @param bloqueExpansion Cantidad de plazas a anadir cuando se amplia el aparcamiento
	 * @param plazasSinCargador Numero inicial de plazas en el aparcamiento sin cargador
	 * @param plazasConCargador  Numero inicial de plazas en el aparcamiento con cargador
	 * @param fianza Cantidad de dinero que se requiere como fianza por el alquiler
	 * @throws IllegalArgumentException si el ID, nombre o direccion son nulos o vacios
	 * @throws IllegalArgumentException si las coordenadas son nulas
	 * @throws IllegalArgumentException si el bloque de expansion es negativo
	 * @throws IllegalArgumentException si las plazas iniciales son negativas
	 */
	public EcoRiderParking(String id, String nombre, String direccion, Coordenadas coordenadas, int bloqueExpansion, 
			int plazasSinCargador, int plazasConCargador, double fianza, double tasaAlquiler) {
		if (id == null || id.trim().isEmpty() || nombre == null || nombre.trim().isEmpty() 
				|| direccion == null || direccion.trim().isEmpty()) {
	        throw new IllegalArgumentException("ID, nombre y direccion no pueden ser nulos o vacios.");
	    }
	    if (coordenadas == null) {
	        throw new IllegalArgumentException("Las coordenadas no pueden ser nulas.");
	    }
	    if (bloqueExpansion < 0) {
	        throw new IllegalArgumentException("El bloque de expansion debe ser un valor positivo.");
	    }
	    if (plazasSinCargador < 0 | plazasConCargador < 0) {
	        throw new IllegalArgumentException("Las plazas iniciales no pueden ser negativas.");
	    }
	    if(fianza <= 0) {
	        throw new IllegalArgumentException("La fianza debe ser mayor que 0");
	    }
	    if(tasaAlquiler <= 0) {
	        throw new IllegalArgumentException("La tasa de alquiler debe ser mayor que 0");
	    }
		this.id = id;
		this.nombre = nombre;
		this.direccion = direccion;
		this.coordenadas = coordenadas;
		this.bloqueExpansion = bloqueExpansion;
		this.fianza = fianza;
		this.plazas = new ArrayList<>();
		this.tasaAlquiler = tasaAlquiler;
		for(int i = 0; i < plazasSinCargador; i++) {
			String idPlaza = "P_SC" + (i + 1);
			PlazaSinCargador plaza = new PlazaSinCargador(idPlaza,EstadoPlaza.DISPONIBLE);
			plazas.add(plaza);
		}
	
		for(int i = 0; i < plazasConCargador; i++) {
			String idPlaza = "P_CC" + (plazasSinCargador + i + 1);
			String idCargador = "C_defecto";
			Cargador cargadorDefecto = new CargadorRapido(idCargador,23,5);
			
			Plaza plaza = new PlazaConCargador(idPlaza,EstadoPlaza.DISPONIBLE,cargadorDefecto);
			plazas.add(plaza);
		}
	}
	/**
	 * Devuelve el identificador unico del aparcamiento
	 * @return El ID del aparcamiento
	 */
	public String getId(){
		return id;
	}
	
	
	/**
	 * Devuelve el nombre del aparcamiento
	 * @return El nombre del aparcamiento
	 */
	public String getNombre() {
		return nombre;
	}
	
	/**
	 * Modifica el nombre del aparcamiento
	 * @param nombre El nuevo nombre del aparcamiento
	 * @throws IllegalArgumentException si el nombre es nulo o vacio
	 */
	public void setNombre(String nombre) {
		if (nombre == null || nombre.trim().isEmpty()) {
	        throw new IllegalArgumentException("Nombre no puede ser nulo o vacio.");
	    }
		this.nombre = nombre;
	}

	/**
	 * Devuelve la direccion postal del aparcamiento
	 * @return La direccion del aparcamiento
	 */
	public String getDireccion() {
		return direccion;
	}

	/**
	 * Modifica la direccion del aparcamiento
	 * @param direccion La nueva direccion del aparcamiento
	 * @throws IllegalArgumentException si la direccion es nula o vacia
	 */
	public void setDireccion(String direccion) {
		if( direccion == null|| direccion.trim().isEmpty()) {
			throw new IllegalArgumentException("La direccion no puede ser nula o vacia.");
		}
		this.direccion = direccion;
	}

	/**
	 * Devuelve las coordenadas GPS del aparcamiento
	 * @return Objeto Coordenadas que contiene la latitud y longitud
	 */
	public Coordenadas getCoordenadas() {
		return coordenadas;
	}
	
	/**
	 * Devuelve la cantidad de plazas que se amplian en cada ampliacion
	 * @return El tamano del bloque de expansion
	 */
	public int getBloqueExpansion() {
		return bloqueExpansion;
	}
	
	/**
	 * Modifica la cantidad de plazas que se amplian en cada ampliacion.
	 * @param bloqueExpansion El nuevo tamano del bloque de expansion
	 * @throws IllegalArgumentException si el bloque de expansion es negativo
	 */
	public void setBloqueExpansion(int bloqueExpansion) {
		if(bloqueExpansion < 0) {
			throw new IllegalArgumentException("El bloque de expansion es negativo.");
		}
		this.bloqueExpansion = bloqueExpansion;
	}
	
	/**
	 * Devuelve la fianza del aparcamiento
	 * @return double de la cantidad de la fianza
	 */
	public double getFianza() {
		return fianza;
	}
	
	/**
	 * Modifica la fianza del aparcamiento
	 * @param fianza
	 */
	public void setFianzaAparcamiento(double fianza) {
		if(fianza <= 0) {
			throw new IllegalArgumentException("La fianza no puede ser menor o igual a 0");
		}
		this.fianza = fianza;
	}
	
	/**
	 * Devuelve la cantidad total de plazas en el aparcamiento
	 * @return El numero total de plazas
	 */
	public int getTotalPlazas() {
		return plazas.size();
	}
	
	/**
	 * Devuelve una copia de la lista de plazas, permitiendo solo operaciones de solo lectura
	 * @return Un nuevo ArrayList que contiene todas las plazas
	 */
	public ArrayList<Plaza> getPlazas() {
		ArrayList<Plaza> plazas = new ArrayList<>(this.plazas);
		
		return plazas;
	}
	
	/**
	 * Modifica la lista completa de plazas del aparcamiento, 
	 * hay que tener en cuenta que reemplaza todas las plazas existentes
	 * @param plazas La nueva lista de plazas. No debe ser nula
	 * @throws IllegalArgumentException si la lista de plazas es nula o vacia
	 */
	public void setPlazas(ArrayList<Plaza> plazas) {
	    if (plazas == null || plazas.isEmpty()) {
	    	throw new IllegalArgumentException("La lista de plazas es nula o vacia.");
	    }
	    this.plazas = new ArrayList<>(plazas);
	}
	
	/**
	 * Devuelve la cantidad de plazas ocupadas
	 * @return El numero de plazas en estado OCUPADA
	 */
	public int getOcupados() {
		int nPlazasOcupadas = 0;
		for(int i = 0; i < plazas.size(); i++) {
			Plaza plaza = plazas.get(i);
			if(plaza.getEstado() == EstadoPlaza.OCUPADA) {
				nPlazasOcupadas++;
			}
		}
		return nPlazasOcupadas;
	}
	
	/**
	 * Devuelve la cantidad de plazas disponibles 
	 * @return El numero de plazas en estado DISPONIBLE
	 */
	public int getDisponibles() {
		int nPlazasDisponibles = 0;
		for(int i = 0; i < plazas.size(); i++) {
			Plaza plaza = plazas.get(i);
			if(plaza.getEstado() == EstadoPlaza.DISPONIBLE) { 
				nPlazasDisponibles++;
			}
		}
		return nPlazasDisponibles;
	}

	/**
	 * Devuelve la cantidad de plazas inoperativas
	 * @return El numero de plazas en estado INOPERATIVA
	 */
	public int getInoperativas() {
		int nPlazasInoperativas = 0;
		for(int i = 0; i < plazas.size(); i++) {
			Plaza plaza = plazas.get(i);
			if(plaza.getEstado() == EstadoPlaza.INOPERATIVA) {
				nPlazasInoperativas++;
			}
		}
		return nPlazasInoperativas;
	}
	
	/**
	 * Devuelve la cantidad de plazas reservadas
	 * @return El numero de plazas en estado RESERVADA
	 */
	public int getReservadas() {
		int nPlazasReservadas = 0;
		for(int i = 0; i < plazas.size(); i++) {
			Plaza plaza = plazas.get(i);
			if(plaza.getEstado() == EstadoPlaza.RESERVADA) {
				nPlazasReservadas++;
			}
		}
		return nPlazasReservadas;
	}
	/**
	 * Devuelve el estado de una plaza buscando por su identificador
	 * @param idPlaza El identificador unico de la plaza dentro del aparcamiento
	 * @return El estado de la plaza (DISPONIBLE, OCUPADA, RESERVADA, INOPERATIVA) o nulo si el ID no existe
	 * @throws IllegalArgumentException si el ID de la plaza es nulo o vacio
	 */
	public EstadoPlaza getEstadoPlaza(String idPlaza) {
		 if (idPlaza == null || idPlaza.trim().isEmpty()) {
		    	throw new IllegalArgumentException("La lista de plazas es nula o vacia.");
		 }
		 for(int i = 0; i < plazas.size(); i++) {
			Plaza plaza = plazas.get(i);
			if(plaza.getId().equals(idPlaza)) {
				return plaza.getEstado();
			}
		 }
		 throw new IllegalArgumentException("El ID no esta en la lista");
	}
	
	/**
	 * Devuelve la tasa de alquiler relacionada al parking
	 * @return la tasa de alquiler relacionada al parking
	 */
	public double getTasaAlquiler() {
		return tasaAlquiler;
	}

	/**
	 * Modifica la tasa de alquiler relacionada al parking
	 * @param tasaAlquiler
	 * @throws IllegalArgumentException si la tasa es 0 o menor que 0
	 */
	public void setTasaAlquiler(double tasaAlquiler) {
		if(tasaAlquiler <= 0) {
			throw new IllegalArgumentException("La cantidad no puede ser 0 o menor que 0");
		}
		this.tasaAlquiler = tasaAlquiler;
	}

	/**
	 * Intenta alquilar un vehiculo en la plaza especificada, descontando la fianza de la tarjeta del cliente
	 * Se realiza de manera que, una plaza esta ocupada o reservada cuando hay en ella un vehiculo disponible para alquilar
	 * @param idPlaza El identificador de la plaza donde se intenta alquilar
	 * @param tarjetaCliente La tarjeta monedero del cliente para gestionar la fianza
	 * @param ocupantes numero de personas que alquilan el vehiculo
	 * @return true si el alquiler fue exitoso (la plaza estaba OCUPADA o RESERVADA y el saldo es suficiente),
	 * false en caso contrario (saldo insuficiente, plaza ocupada/inoperativa, o ID no encontrado)
	 * @throws IllegalArgumentException si el ID de la plaza o la tarjeta cliente son nulos o vacios
	 * @throws IllegalArgumentException si la tarjetaCliente es nula
	 * @throws IllegalArgumentException si el estado de la plaza no es OCUPADA o RESERVADA
	 * @throws IllegalArgumentException si no hay un vehiculo en la plaza
	 */
	public void alquilarVehiculo(String idPlaza, TarjetaMonedero tarjetaCliente, int ocupantes) {
		if (idPlaza == null || idPlaza.trim().isEmpty()) {
	    	throw new IllegalArgumentException("La lista de plazas es nula o vacia.");
		}
		if (tarjetaCliente == null) {
	        throw new IllegalArgumentException("La tarjeta del cliente no puede ser nula.");
	    }
		if (ocupantes <= 0) {
			throw new IllegalArgumentException("El numero de ocupantes no puede ser ni 0 ni negativo");
		}
		Plaza plaza = buscaPlaza(idPlaza);
		EstadoPlaza estado = plaza.getEstado();
		if((estado == EstadoPlaza.OCUPADA || estado == EstadoPlaza.RESERVADA) && plaza.getVehiculoAparcado() != null) {
			String credencialdeDescarga = "6Z1y00Nm31aA-571";
			plaza.getVehiculoAparcado().setNumeroOcupantes(ocupantes);
			double fianza = plaza.getVehiculoAparcado().getFianzaAPagar(this.fianza);
			if (tarjetaCliente.getSaldoActual() < fianza) {
				throw new IllegalArgumentException("Saldo insuficiente");
		    }else {
				tarjetaCliente.descontarDelSaldo(credencialdeDescarga, fianza);
				plaza.setDisponible();
				plaza.setVehiculoAparcado(null);
		    }
		}else {
			throw new IllegalArgumentException("La plaza no cumple las condiciones para efectuar el alquiler");
		}
		
	}
	
	/**
	 * Devuelve un vehiculo en la plaza especificada, descargando el saldo del cliente con la fianza
	 * @param idPlaza El identificador de la plaza donde se intenta devolver
	 * @param tarjetaCliente La tarjeta monedero del cliente para gestionar la fianza
	 * @param vehiculo El vehiculo que se devuelve
	 * @return true si la devolucion fue exitosa, false en caso contrario.
	 * @throws IllegalArgumentException si el ID de la plaza o la tarjeta cliente son nulos o vacios
	 * @throws IllegalArgumentException si la tarjetaCliente es nula
	 * @throws IllegalArgumentException si el vehiculo es nulo
	 * @throws IllegalArgumentException si el saldo  es insuficiente
	 * @throws IllegalArgumentException si la plaza no esta disponible
	 * @throws IllegalArgumentException si el vehiculo es electrico y la plaza no tiene cargador
	 * @throws IllegalArgumentException si el cargador de la plaza es de corriente continua y se quiere devolver una moto electrica
	 * @throws IllegalArgumentException si el cargador de la plaza es de corriente alterna y se quiere devolver un coche electrico
	 */
	public void devolverVehiculo(String idPlaza, TarjetaMonedero tarjetaCliente, Vehiculo vehiculo) {
		if (idPlaza == null || idPlaza.trim().isEmpty()) {
	    	throw new IllegalArgumentException("La lista de plazas es nula o vacia.");
		}
		if (tarjetaCliente == null) {
	        throw new IllegalArgumentException("La tarjeta del cliente no puede ser nula.");
	    }
		if (vehiculo == null) {
	        throw new IllegalArgumentException("El vehiculo no puede ser nulo.");
	    }
		Plaza plaza = buscaPlaza(idPlaza);
		EstadoPlaza estado = plaza.getEstado();
		if(estado != EstadoPlaza.DISPONIBLE) {
			throw new IllegalArgumentException("La plaza no cumple las condiciones para efectuar la devolucion");
		}
		if(vehiculo.esCocheElectrico() && plaza.getCargador().getCorriente() == TipoCorriente.ALTERNA) {
		    if(plaza.getCargador().getPotenciaRecarga() >= 9) {
		        throw new IllegalArgumentException("El cargador alterna debe tener menos de 9 kWh para coches");
		    }
		}
		if(vehiculo.esCocheElectrico() && plaza.getCargador().getCorriente() == TipoCorriente.CONTINUA) {
		    if(plaza.getCargador().getPotenciaRecarga() < 100) {
		        throw new IllegalArgumentException("El cargador continua debe tener al menos 100 kWh para coches");
		    }
		}
		if(vehiculo.esMotoElectrica()&&plaza.getCargador().getCorriente() == TipoCorriente.CONTINUA) {
			throw new IllegalArgumentException("El cargador de la plaza no cumple las condiciones para efectuar la devolucion de la moto");
		}
		String credencialdeDescarga = "6Z1y00Nm31aA-571";
		double alquiler = plaza.getPagoAlquiler(tasaAlquiler);
		double fianza = vehiculo.getFianzaAPagar(this.fianza);
		if (tarjetaCliente.getSaldoActual() < alquiler) {
	        throw new IllegalArgumentException("Saldo insuficiente");
	    }else {
			tarjetaCliente.descontarDelSaldo(credencialdeDescarga, alquiler);
			
	    }
		String credencialdeCarga = "A156Bv09_1zXo894";
		tarjetaCliente.recargaSaldo(credencialdeCarga, fianza);
		plaza.setVehiculoAparcado(vehiculo);
		plaza.setOcupada();
		vehiculo.rellenarDeposito();
	}
	
	/**
	 * Busca en el array de plazas una que corresponda con la entrada
	 * @param idPlaza plaza para encontrar
	 * @return el objeto Plaza si lo encuentra
	 * @throws IllegalArgumentException si el id no corresponde a ninguna plaza existente
	 */
	public Plaza buscaPlaza(String idPlaza) {
		for(int i = 0; i < plazas.size(); i++) {
			Plaza plaza = plazas.get(i);
			if(plaza.getId().equals(idPlaza)){
				return plaza;
			}
		}
		throw new IllegalArgumentException("El id no corresponde a ninguna plaza existente");
	}

	
	
	/**
	 * Calcula la distancia entre el aparcamiento actual y una coordenada GPS de referencia
	 * El calculo se realiza mediante la formula del Haversine
	 * @param coordenadas El punto de referencia
	 * @return La distancia en metros
	 * @throws IllegalArgumentException si las coordenadas de referencia son nulas
	 */
	public double distancia(Coordenadas coordenadas) {
		if(coordenadas == null) {
			throw new IllegalArgumentException("Las coordenadas de referencia son nulas");
		}
		double radioTierra = 6371000; //Radio de la tierra en metros
		double lat1Rad = Math.toRadians(this.coordenadas.getLatitudGD());
	    double lat2Rad = Math.toRadians(coordenadas.getLatitudGD());
		double dLat = Math.toRadians(coordenadas.getLatitudGD() - this.coordenadas.getLatitudGD());
		double dLon = Math.toRadians(coordenadas.getLongitudGD() - this.coordenadas.getLongitudGD());
		double a = Math.sin(dLat / 2) * Math.sin(dLat / 2) + 
	               Math.cos(lat1Rad) * Math.cos(lat2Rad) * (Math.sin(dLon / 2) * Math.sin(dLon / 2));
		double c = 2*Math.atan2(Math.sqrt(a),Math.sqrt(1-a));
		return radioTierra*c;
	}
	
	/**
	 * Calcula la distancia entre el aparcamiento actual y otro aparcamiento de referencia
	 * @param aparcamiento El aparcamiento de referencia
	 * @return La distancia en metros
	 * @throws IllegalArgumentException si el aparcamiento de referencia es nulo
	 */
	public double distanciaAlAparcamientoACoordenada(EcoRiderParking aparcamiento) {
		if(aparcamiento == null) {
			throw new IllegalArgumentException("El aparcamiento de referencia es nulo");
		}
		return distancia(aparcamiento.getCoordenadas());
	}
	
	
	/**
	 * Agrega plazas nuevas al aparcamiento predeterminadas
	 * Las nuevas plazas se inicializan en estado DISPONIBLE
	 */
	public void ampliar() {
		int plazasActuales = plazas.size();
		for(int i = 0; i < bloqueExpansion; i++) {
			String nuevoID = "P" + (plazasActuales + i + 1);
			Plaza plazaNueva = new PlazaSinCargador(nuevoID, EstadoPlaza.DISPONIBLE);
			plazas.add(plazaNueva);
		}
	}
	
	/**
     * Devuelve una representación en cadena del objeto EcoRiderParking.
     * @return Una cadena informativa del estado del aparcamiento.
     */
    @Override
    public String toString() {
        return "EcoRiderParking{" +
               "id= " + id +
               ", nombre= " + nombre +
               ", direccion= " + direccion +
               ", coordenadas= " + coordenadas.toString() + 
               ", numTotalPlazas= " + plazas.size() +
               ", bloqueExpansion= " + bloqueExpansion +
               ", fianza= " + fianza + " €" +
               ", tasaAlquiler= " + tasaAlquiler + " €/h" +
               '}';
    }
    
    /**
     * Compara este aparcamiento con otro objeto. Dos aparcamientos son iguales si tienen el mismo ID.
     * @param obj El objeto a comparar.
     * @return true si los objetos son iguales, false en caso contrario.
     */
    @Override
    public boolean equals(Object obj) {
        // 1. Referencia al mismo objeto
        if (this == obj) {
            return true;
        }
        // 2. Objeto nulo o de otra clase
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        // 3. Conversión de tipo
        EcoRiderParking other = (EcoRiderParking) obj;
        
        // 4. Comparación por el atributo clave (ID)
        return Objects.equals(id, other.id); 
    }
  
    /**
	 * Crea y devuelve una copia superficial de este aparcamiento.
	 * @return Una nueva instancia de EcoRiderParking clonada.
	 */
    @Override
    public EcoRiderParking clone() {
    	EcoRiderParking copia = null;
		try {
			copia =(EcoRiderParking) super.clone();
		}catch(CloneNotSupportedException e){
			//No sucede si la clase no es cloneable
		}
		return copia;
    }
}
