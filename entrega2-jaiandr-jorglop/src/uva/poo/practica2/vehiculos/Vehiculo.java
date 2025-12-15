package uva.poo.practica2.vehiculos;

import java.util.ArrayList;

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
	private ArrayList<Double> kmPorAlquiler;
	private double kmTotales;
	
	/**
	 * Construye un vehiculo ya sea de gasolina o electrico
	 * @param id
	 * @param marca
	 * @param modelo
	 * @param matricula
	 * @param kmTotales
	 * @throws IllegalArgumentException si el id, marca o matricula son nulos o vacios
	 * @throws IllegalArgumentException si los kilometros totales son menores a 0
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
		this.kmPorAlquiler = new ArrayList<>();
		this.kmTotales = kmTotales;
	}
	
	/**
	 * Función para calcular la autonomia del vehiculo desde las clases hijas de vehiculo en el momento en el que se crean
	 * @param kmAutonomia
	 */
	protected void setKmAutonomia(double kmAutonomia) {
		this.kmAutonomia = kmAutonomia;
	}
	/**
	 * Funcion para diferenciar si un vehiculo es electrico o de gasolina
	 * @return true si es electrico, false si es de gasolina
	 */
	public abstract boolean esMotoElectrica();
	
	public abstract boolean esCocheElectrico();
	
	public abstract void setNumeroOcupantes(int numeroOcupantes);
	
	/**
	 * Funcion para calcular los km de autonomia del vehiculo
	 * @param consumoMedio
	 * @return la autonomia del vehiculo en km
	 */
	public abstract double calcularAutonomia();
	
	/**
	 * Funcion para obtener el valor del alquiler
	 * @param tasaAlquiler
	 * @return el valor del alquiler
	 */
	public abstract double getPagoAlquiler(double tasaAlquiler);
	
	/**
	 * Devuelve la fianza a pagar correspondiente a cada vehiculo
	 * @param fianza
	 * @return la fianza a pagar correspondiente a cada vehiculo
	 */
	public abstract double getFianzaAPagar(double fianza);
	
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
	 * Devuelve una lista de los kilometros hechos en los alquileres del vehiculo
	 * @return Los kilometros en el ultimo alquiler del vehiculo
	 */
	public ArrayList<Double> getKmPorAlquiler() {
		ArrayList<Double> lista = new ArrayList<>();
		for(int i = 0; i < this.kmPorAlquiler.size(); i++) {
			lista.add(kmPorAlquiler.get(i));
		}
		return lista;
	}
	
	/**
	 * Devuelve los kilometros totales del vehiculo
	 * @return Los kilometros totales del vehiculo
	 */
	public double getKmTotales() {
		return kmTotales;
	}
	
	/**
	 * Introduce un nuevo alquiler la lista de los kilometros realizados por alquiler del vehiculo y suma los km a los km totales
	 * @param kmRecorridos
	 */
	public void nuevoAlquiler(double kmRecorridos) {
		this.kmPorAlquiler.add(kmRecorridos);
		this.kmTotales = kmRecorridos + this.kmTotales;
	}
	
	/**
	 * Modifica los kilometros totales recorridos por el vehiculo
	 * @param kmTotales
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
			copia.kmPorAlquiler = new ArrayList<>(this.kmPorAlquiler);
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
		return Objects.equals(this.matricula, otro.matricula);
	}
}