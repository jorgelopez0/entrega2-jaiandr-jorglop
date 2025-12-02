package uva.poo.practica2;
/**
 * Representa un vehiculo en una plaza.
 * @author @author jaiandr, jorglop.
 *
 */
public abstract class Vehiculo {
	private String id;
	private String marca;
	private String modelo;
	private String matricula;
	private double kmAutonomia;
	private double kmPorAlquiler;
	private double kmTotales;
	
	
	public Vehiculo(String id, String marca, String modelo, String matricula, double kmAutonomia, double kmPorAlquiler, double kmTotales){
		//TODO: Poner excepciones cuando la inician en null o negativo
		
		this.id = id;
		this.marca = marca;
		this.matricula = matricula;
		this.modelo = modelo;
		this.kmAutonomia = kmAutonomia;
		this.kmPorAlquiler = kmPorAlquiler;
		this.kmTotales = kmTotales;
	}
	//getters
	public String getId() {
		return id;
	}
	
	public String getMarca() {
		return marca;
	}
	
	public String getModelo() {
		return modelo;
	}
	
	public String getMatricula() {
		return matricula;	
	}
	
	public double getKmAutonomia() {
		return kmAutonomia;
	}
	
	public double getKmPorAlquiler() {
		return kmPorAlquiler;
	}
	
	public double getKmTotales() {
		return kmTotales;
	}
	
	//setters
	public void setKmPorAlquiler(double kmPorAlquiler) {
		if(kmPorAlquiler <= 0) {
			throw new IllegalArgumentException("Los kilometros alquilados son 0 o negativos");
		}
		this.kmPorAlquiler = kmPorAlquiler;
	}
	
	public void setKmTotales(double kmTotales) {
		if(kmTotales < 0) {
			throw new IllegalArgumentException("Los kilometros totales son negativos");
		}
		if(kmTotales < this.kmTotales) {
			throw new IllegalAccessError("Los kilometros totales son menores de los que ya habia");
		}
		this.kmTotales = kmTotales;
	}
	
	//TODO: toString, equals, clone

}
