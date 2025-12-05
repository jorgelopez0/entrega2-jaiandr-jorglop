package uva.poo.practica2;

public class PlazaConCargador extends Plaza{
	
	private Cargador cargador;
	
	public PlazaConCargador(String id, EstadoPlaza estado, Cargador cargador) {
		super(id, estado);
		if (cargador == null) {
            throw new IllegalArgumentException("La plaza con cargador requiere un cargador no nulo.");
        }
        this.cargador = cargador;
	}
	
	public PlazaConCargador(String id, EstadoPlaza estado, Cargador cargador, Vehiculo vehiculo) {
		super(id, estado, vehiculo);
		if (cargador == null) {
            throw new IllegalArgumentException("La plaza con cargador requiere un cargador no nulo.");
        }
        this.cargador = cargador;
	}

	@Override
	public boolean tieneCargador() {
		return true;
	}
	
	public Cargador getCargador() {
		return cargador;
	}

}
