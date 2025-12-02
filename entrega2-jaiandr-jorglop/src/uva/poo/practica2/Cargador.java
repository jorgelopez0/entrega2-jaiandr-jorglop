package uva.poo.practica2;

public class Cargador {

	private String id;
	private TipoCorriente corriente;
	private double potenciaRecarga;
	private double tarifaPorKWh;
	private TipoCargador tipo;
	
	public Cargador(String id, TipoCorriente corriente, double potenciaRecarga, double tarifaPorKWh, TipoCargador tipo ) {
		this.id = id;
		this.corriente = corriente;
		this.potenciaRecarga = potenciaRecarga;
		this.tarifaPorKWh = tarifaPorKWh;
		this.tipo = tipo;
	}
	

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public TipoCorriente getCorriente() {
		return corriente;
	}

	public void setCorriente(TipoCorriente corriente) {
		this.corriente = corriente;
	}

	public double getPotenciaRecarga() {
		return potenciaRecarga;
	}

	public void setPotenciaRecarga(double potenciaRecarga) {
		this.potenciaRecarga = potenciaRecarga;
	}

	public double getTarifaPorKWh() {
		return tarifaPorKWh;
	}

	public void setTarifaPorKWh(double tarifaPorKWh) {
		this.tarifaPorKWh = tarifaPorKWh;
	}
	
	public TipoCargador getTipo() {
		return tipo;
	}

	public void setTipo(TipoCargador tipo) {
		this.tipo = tipo;
	}
}
