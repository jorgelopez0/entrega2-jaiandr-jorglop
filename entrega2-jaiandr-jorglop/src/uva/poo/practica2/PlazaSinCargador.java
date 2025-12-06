package uva.poo.practica2;
/**
 * 
 * @author jaiandr, jorglop.
 *
 */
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
