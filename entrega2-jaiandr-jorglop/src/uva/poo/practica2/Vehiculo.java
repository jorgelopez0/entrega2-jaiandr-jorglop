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
}
