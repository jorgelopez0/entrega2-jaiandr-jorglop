package uva.poo.practica2.vehiculos;



import java.util.Objects;
/**
 * Representa un vehiculo en una plaza.
 * @author jaiandr, jorglop.
 *
 */
public abstract class Vehiculo implements Cloneable{
	private String id;
	private String marca;
	private String modelo;
	private String matricula;
	private double kmAutonomia;
	private double kmTotales;
	private double kmRecorridos;
	
	/**
	 * Construye un vehiculo ya sea de gasolina o electrico 
	 * @param id del vehiculo
	 * @param marca del vehiculo
	 * @param modelo del vehiculo
	 * @param matricula del vehiculo
	 * @param kmTotales del vehiculo
	 * @throws IllegalArgumentException si el id, marca o matricula son nulos o vacios
	 * @throws IllegalArgumentException si los kilometros totales son menores a 0
	 * @throws IllegalArgumentException La matricula solo puede tener 4 numeros y 3 letras
	 */
	public Vehiculo(String id, String marca, String modelo, String matricula, double kmTotales){
		if(id == null || marca == null || modelo == null || matricula == null ||
				id.trim().isEmpty()|| marca.trim().isEmpty()|| modelo.trim().isEmpty()|| matricula.trim().isEmpty()) {
			throw new IllegalArgumentException("Id, marca y matricula no pueden ser nulos o vacios.");
		}
		if(kmTotales < 0) {
			throw new IllegalArgumentException("Los kilometros totales deben de ser un valor positivo.");
		}
		if(matricula.length()!= 7) {
			throw new IllegalArgumentException("La matricula solo puede tener 4 numeros y 3 letras");
		}
		
		this.id = id;
		this.marca = marca;
		this.matricula = matricula;
		this.modelo = modelo;
		this.kmAutonomia = 0.0;
		this.kmTotales = kmTotales;
		this.kmRecorridos = 0;
	}
	
	/**
	 * calcula la autonomia del vehiculo
	 * @param kmAutonomia del vehiculo
	 */
	protected void setKmAutonomia(double kmAutonomia) {
		this.kmAutonomia = kmAutonomia;
	}
	/**
	 * Funcion para diferenciar si un vehiculo es electrico o de gasolina
	 * y difereciar moto y coche electrica
	 * @return true si es electrico, false si es de gasolina
	 */
	public abstract boolean esMotoElectrica();
	
	/**
	 * Funcion para diferenciar si un vehiculo es electrico o de gasolina
	 * y difereciar moto y coche electrica
	 * @return true si es electrico, false si es de gasolina
	 */
	public abstract boolean esCocheElectrico();
	
	/**
	 * Modifica el numero de ocupantes del vehiculo al alquilarse
	 * @param numeroOcupantes numero de ocupantes en el vehiculo
	 */
	public abstract void setNumeroOcupantes(int numeroOcupantes);
	
	/**
	 * Funcion para calcular los km de autonomia del vehiculo
	 * @return la autonomia del vehiculo en km
	 */
	public abstract double calcularAutonomia();
	
	/**
	 * Funcion para obtener el valor del alquiler
	 * @return el valor del alquiler
	 */
	public abstract double getRecarga();
	
	/**
	 * Devuelve la fianza a pagar correspondiente a cada vehiculo
	 * @param fianza pago
	 * @return la fianza a pagar correspondiente a cada vehiculo
	 */
	public abstract double getFianzaAPagar(double fianza);
	
	
	/**
	 * Indica que se recarga la bateria o se llena en deposito
	 */
	public abstract void rellenarDeposito();
	
	/**
	 * Devuelve el id del vehiculo
	 * @return El identificador del vehiculo
	 */
	public String getId() {
		return id;
	}
	
	/**
	 * Devuelve la marca del vehiculo
	 * @return La del vehiculo
	 */
	public String getMarca() {
		return marca;
	}
	
	/**
	 * Devuelve el modelo del vehiculo
	 * @return El modelo del vehiculo
	 */
	public String getModelo() {
		return modelo;
	}
	
	/**
	 * Devuelve la matricula del vehiculo
	 * @return La matricula del vehiculo
	 */
	public String getMatricula() {
		return matricula;	
	}
	
	/**
	 * Devuelve la autonomia del vehiculo
	 * @return La autonomia del vehiculo
	 */
	public double getKmAutonomia() {
		return kmAutonomia;
	}
	
	/**
	 * Devuelve los kilometros totales del vehiculo
	 * @return Los kilometros totales del vehiculo
	 */
	public double getKmTotales() {
		return kmTotales;
	}
	
	/**
	 * Devuelve los kilometros recorridos en el alquiler del vehiculo
	 * @return Los kilometros recorridos en el alquiler del vehiculo
	 */
	public double getKmRecorridos() {
		return this.kmRecorridos;
	}
	
	/**
	 * Modifica los kilometros totales recorridos por el vehiculo
	 * @param kmTotales kilometros que tiene el vehiculo
	 * @throws IllegalArgumentException si los nuevos kilometros totales son menores a 0
	 * @throws IllegalArgumentException si los kilometros totales nuevos son inferiores a los anteriores
	 */
	public void setKmTotales(double kmTotales) {
		if(kmTotales < 0) {
			throw new IllegalArgumentException("Los kilometros totales son negativos");
		}
		if(kmTotales < this.kmTotales) {
			throw new IllegalArgumentException("Los kilometros totales son menores de los que ya habia");
		}
		this.kmTotales = kmTotales;
	}
	
	/**
	 * Modifica los kmRecorridos, dato que se obtiene de cada vehiculo al devolver cada vehiculo
	 * @param kmRecorridos kilometros recorridos por el vehiculo
	 * @throws IllegalArgumentException si los km son menores o iguales a 0
	 */
	public void setKmRecorridos(double kmRecorridos) {
		if(kmRecorridos <= 0) {
			throw new IllegalArgumentException("los kilometros no pueden ser 0 menor a 0");
		}
		this.kmRecorridos = kmRecorridos;
	}
	
	/**
     * Devuelve una representacion en cadena de la instancia de Vehiculo.
     * @return String con los detalles basicos del vehiculo.
     */
	@Override
	public String toString() {
		return "Vehiculo ID= " + id + ", Marca= " + marca + ", Modelo= " + modelo + 
				", Matricula= " + matricula + ", Autonomia= " + kmAutonomia + 
				" km, KmTotales= " + kmTotales + " km";
	}
	
	/**
     * Crea y devuelve una copia exacta de este objeto Vehiculo.
     * @return Una instancia clonada de Vehiculo.
     */
	@Override
	public Vehiculo clone(){
		Vehiculo copia = null;
		try {
			copia =(Vehiculo) super.clone();
		}catch(CloneNotSupportedException e){
			//No sucede si la clase no es cloneable
		}
		return copia;
	}
	
	/**
     * Indica si algun otro objeto es "igual a" este.
     * Se considera que dos vehiculos son iguales si tienen la misma matricula.
     * @param obj Objeto de referencia con el que comparar.
     * @return true si este objeto es el mismo que el argumento obj; false en caso contrario.
     */
	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		}
		if(obj == null) {
			return false;
		}
		if(!(obj instanceof Vehiculo)) {
			return false;
		}
		Vehiculo otro = (Vehiculo) obj;

        if (this.getKmAutonomia() != otro.getKmAutonomia()) {
            return false;
        }
        if (this.getKmTotales() != otro.getKmTotales()) {
            return false;
        }
        if (this.getKmRecorridos() != otro.getKmRecorridos()) {
            return false;
        }
		return Objects.equals(this.matricula, otro.matricula);
	}

	
}