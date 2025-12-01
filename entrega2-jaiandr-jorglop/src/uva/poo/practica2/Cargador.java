package uva.poo.practica2;

public class Cargador {

	private String id;
	private TipoCorriente corriente;
	private double potenciaRecarga;
	private double tarifaPorKWh;
	
	public Cargador(String id, TipoCorriente corriente, double potenciaRecarga, double tarifaPorKWh) {
		this.id = id;
		this.corriente = corriente;
		this.potenciaRecarga = potenciaRecarga;
		this.tarifaPorKWh = tarifaPorKWh;
	}
}
