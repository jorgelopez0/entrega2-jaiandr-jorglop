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


	public String getId() {
		return id;
	}


	public void setId(String id) {
		this.id = id;
	}


	public String getMarca() {
		return marca;
	}


	public void setMarca(String marca) {
		this.marca = marca;
	}


	public String getModelo() {
		return modelo;
	}


	public void setModelo(String modelo) {
		this.modelo = modelo;
	}


	public String getMatricula() {
		return matricula;
	}


	public void setMatricula(String matricula) {
		this.matricula = matricula;
	}


	public double getKmAutonomia() {
		return kmAutonomia;
	}


	public void setKmAutonomia(double kmAutonomia) {
		this.kmAutonomia = kmAutonomia;
	}


	public double getKmPorAlquiler() {
		return kmPorAlquiler;
	}


	public void setKmPorAlquiler(double kmPorAlquiler) {
		this.kmPorAlquiler = kmPorAlquiler;
	}


	public double getKmTotales() {
		return kmTotales;
	}


	public void setKmTotales(double kmTotales) {
		this.kmTotales = kmTotales;
	}
	
	

}
