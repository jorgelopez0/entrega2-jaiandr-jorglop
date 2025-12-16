package uva.poo.practica2.plazas;

import uva.poo.practica2.cargadores.Cargador;
import uva.poo.practica2.vehiculos.Vehiculo;

/**
 * Representa una plaza con cargador
 * @author jaiandr, jorglop
 *
 */

public class PlazaConCargador extends Plaza{
	
	private Cargador cargador;
	
	/**
	 * Construye una plaza con cargador y sin vehiculo
	 * @param id
	 * @param estado
	 * @param cargador
	 */
	public PlazaConCargador(String id, EstadoPlaza estado, Cargador cargador) {
		super(id, estado);
		if (cargador == null) {
            throw new IllegalArgumentException("La plaza con cargador requiere un cargador no nulo.");
        }
        this.cargador = cargador;
	}
	
	/**
	 * Construye una plaza con cargador y con vehiculo
	 * El vehiculo solo puede ser electrico
	 * @param id
	 * @param estado
	 * @param cargador
	 * @param vehiculo
	 * @throws IllegalArgumentException si el cargador es nulo
	 */
	public PlazaConCargador(String id, EstadoPlaza estado, Cargador cargador, Vehiculo vehiculo) {
		super(id, estado, vehiculo);
		if(!vehiculo.esCocheElectrico() && !vehiculo.esMotoElectrica()) {
			throw new IllegalArgumentException("El vehiculo debe ser a gasolina no puede ser electrico porque no hay cargador");
		}
		if (cargador == null) {
            throw new IllegalArgumentException("La plaza con cargador requiere un cargador no nulo.");
        }
        this.cargador = cargador;
	}

	/**
	 * Indica que la plaza tiene cargador
	 */
	@Override
	public boolean tieneCargador() {
		return true;
	}
	
	/**
	 * Devuelve el cargador de la plaza
	 * @return el cargador de la plaza
	 */
	@Override
	public Cargador getCargador() {
		return cargador;
	}
	
	@Override
	public void setCargador(Cargador cargador) {
		if (cargador == null) {
            throw new IllegalArgumentException("La plaza con cargador requiere un cargador no nulo.");
        }
		this.cargador = cargador;
	}
	@Override
	public void setVehiculoAparcado(Vehiculo vehiculo) {
		if (vehiculo != null) {
			if (!vehiculo.esCocheElectrico() && !vehiculo.esMotoElectrica()) {
				throw new IllegalArgumentException("No se puede aparcar un vehiculo de gasolina en una plaza con cargador.");
			}
		}
		super.setVehiculoAparcado(vehiculo);
	}
	
	@Override
	public double getPagoAlquiler(double tasaAlquiler) {
	    Vehiculo vehiculo = getVehiculoAparcado();
	    if (vehiculo == null) return tasaAlquiler;

	    double costeRecarga = 0;
	    
        double tarifa = this.getCargador().getTarifaPorKWh();
        double kwNecesarios = vehiculo.getRecarga();
        costeRecarga = tarifa * kwNecesarios; // costeRecarga = tarifa * capacidad * (100 - porcentaje) / 100

	    return tasaAlquiler + costeRecarga;
	}
	
	@Override
    public PlazaConCargador clone() {
		return (PlazaConCargador) super.clone();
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
		return "PlazaConCargador [" +super.toString()+"]"+cargador.toString();
	}
}
