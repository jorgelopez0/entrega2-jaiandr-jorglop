package uva.poo.practica2.plazas;

import java.util.Objects;

import uva.poo.practica2.cargadores.Cargador;
import uva.poo.practica2.cargadores.CargadorSemiRapido;
import uva.poo.practica2.vehiculos.Vehiculo;

/**
 * Representa una Plaza sin cargador
 * @author jaiandr, jorglop.
 *
 */
public class PlazaSinCargador extends Plaza{
	
	/**
	 * Construye una plaza sin cargador y vacia
	 * @param id
	 * @param estado
	 */
	public PlazaSinCargador(String id, EstadoPlaza estado) {
		super(id, estado);
	}
	
	/**
	 * Construye una plaza sin cargador pero con vehiculo
	 * El vehiculo debe ser a gasolina no puede ser electrico
	 * @param id
	 * @param estado
	 * @param vehiculo
	 * @throws IllegalArgumentException si el vehiculo es electrico porque en la plaza no hay cargador
	 */
	public PlazaSinCargador(String id, EstadoPlaza estado, Vehiculo vehiculo) {
		super(id,estado,vehiculo);
		if(vehiculo.esCocheElectrico() || vehiculo.esMotoElectrica()) {
			throw new IllegalArgumentException("El vehiculo debe ser a gasolina no puede ser electrico porque no hay cargador");
		}
	}

	@Override
	public boolean tieneCargador() {
		return false;
	}
	
	@Override
	public Cargador getCargador() {
		throw new IllegalArgumentException("Esto es una plaza sin cargador");
	}
	
	@Override
	public void setCargador(Cargador cargador) {
		throw new IllegalArgumentException("Esto es una plaza sin cargador");
	}
	@Override
	public void setVehiculoAparcado(Vehiculo vehiculo) {
		if (vehiculo != null) { 
			if (vehiculo.esCocheElectrico() || vehiculo.esMotoElectrica()) {
				throw new IllegalArgumentException("No se puede aparcar un vehiculo electrico en una plaza sin cargador.");
			}
		}
		super.setVehiculoAparcado(vehiculo);
	}
	@Override
	public double getPagoAlquiler(double tasaAlquiler) {
	    Vehiculo vehiculo = getVehiculoAparcado();
	    if (vehiculo == null) return tasaAlquiler;

	    double costeRecarga = 0;
	    costeRecarga = vehiculo.getRecarga() * 1.5;
	    return tasaAlquiler + costeRecarga;
	}
	
	@Override
    public PlazaSinCargador clone() {
		return (PlazaSinCargador) super.clone();
	}
	
	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		}
		if(obj == null) {
			return false;
		}
		if (!super.equals(obj)) {
            return false;
        }
		if(!(obj instanceof Plaza)) {
			return false;
		}
		if (getClass() != obj.getClass()) {
            return false;
        }
		return true;
	}
	
	@Override
	public String toString() {
		return "PlazaSinCargador [" +super.toString()+"]";
	}
}
