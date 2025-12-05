package uva.poo.practica2;

public class PlazaSinCargador extends Plaza{
	
	public PlazaSinCargador(String id, EstadoPlaza estado) {
		super(id, estado);
	}
	
	public PlazaSinCargador(String id, EstadoPlaza estado, Vehiculo vehiculo) {
		super(id,estado,vehiculo);
	}

	@Override
	public boolean tieneCargador() {
		return false;
	}
}
