package uva.poo.practica2;

public class PlazaSinCargador extends Plaza{
	
	public PlazaSinCargador(String id, EstadoPlaza estado) {
		super(id, estado);
	}

	@Override
	public boolean tieneCargador() {
		return false;
	}
}
