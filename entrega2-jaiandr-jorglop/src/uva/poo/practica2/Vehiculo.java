package uva.poo.practica2;

public abstract class Vehiculo {
	private String id;
	private String marca;
	private String modelo;
	private String matricula;
	private double kmAutonomia;
	private double kmPorAlquiler;
	private double kmTotales;
	
	
	public Vehiculo(String id, String marca, String modelo, String matricula, double kmAutonomia, double kmPorAlquiler, double kmTotales){
		this.id = id;
		this.marca = marca;
		this.matricula = matricula;
		this.modelo = modelo;
		this.kmAutonomia = kmAutonomia;
		this.kmPorAlquiler = kmPorAlquiler;
		this.kmTotales = kmTotales;
	}

}
