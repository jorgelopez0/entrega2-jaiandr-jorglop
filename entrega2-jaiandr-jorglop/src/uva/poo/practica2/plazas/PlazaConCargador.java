package uva.poo.practica2.plazas;

import uva.poo.practica2.cargadores.Cargador;
import uva.poo.practica2.cargadores.TipoCorriente;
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
	 * @param id identificador de la plaza con cargador
	 * @param estado de la plaza con cargador
	 * @param cargador tipo de cargador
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
	 * @param id identficador de la plaza con cargador y vehiculo
	 * @param estado de la plaza con cargador y vehiculo
	 * @param cargador tipo de cargador
	 * @param vehiculo tipo de vehiculo
	 * @throws IllegalArgumentException si el cargador es nulo
	 */
	public PlazaConCargador(String id, EstadoPlaza estado, Cargador cargador, Vehiculo vehiculo) {
		super(id, estado, vehiculo);
		if(!vehiculo.esCocheElectrico() && !vehiculo.esMotoElectrica()) {
			throw new IllegalArgumentException("El vehiculo debe ser electrico porque hay cargador");
		}
		if (cargador == null) {
            throw new IllegalArgumentException("La plaza con cargador requiere un cargador no nulo.");
        }
        this.cargador = cargador;
	}

	/**
	 * Indica que la plaza tiene cargador
	 * @return true si tiene un cargador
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
	/**
	 * Sustituye el cargador de la plaza por uno nuevo.
	 * @param cargador El nuevo cargador (no puede ser nulo).
	 * @throws IllegalArgumentException si el cargador proporcionado es nulo.
	 */
	@Override
	public void setCargador(Cargador cargador) {
		if (cargador == null) {
            throw new IllegalArgumentException("La plaza con cargador requiere un cargador no nulo.");
        }
		this.cargador = cargador;
	}
	/**
	 * Asigna un vehiculo a la plaza controlando el tipo de motor.
	 * Sobrescribe el metodo de la clase padre para garantizar que
	 * solo se aparquen vehiculos electricos.
	 * @param vehiculo El vehiculo a aparcar (o null para liberar la plaza).
	 * @throws IllegalArgumentException si el vehiculo no es electrico.
	 */
	@Override
	public void setVehiculoAparcado(Vehiculo vehiculo) {
		if (vehiculo != null) {
			if (!vehiculo.esCocheElectrico() && !vehiculo.esMotoElectrica()) {
				throw new IllegalArgumentException("No se puede aparcar un vehiculo de gasolina en una plaza con cargador.");
			}
			if(vehiculo.esMotoElectrica()) {
				if(getCargador().getCorriente().equals(TipoCorriente.CONTINUA)) {
					throw new IllegalArgumentException("Una moto solo puede estar en una plaza con corriente alterna");
				}
			}
		}
		super.setVehiculoAparcado(vehiculo);
	}
	/**
	 * Calcula el pago del alquiler para vehiculos de combustion.
	 * La formula aplica un recargo basado en la recarga/consumo del vehiculo.
	 * Formula: Tasa + (Recarga * 1.5).
	 * @param tasaAlquiler La tasa base del parking.
	 * @return El coste total del alquiler.
	 */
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
	/**
	 * Crea una copia superficial de la plaza.
	 * @return Un nuevo objeto PlazaSinCargador clonado.
	 */
	@Override
    public PlazaConCargador clone() {
		return (PlazaConCargador) super.clone();
	}
	/**
	 * Compara esta plaza con otro objeto.
	 * Utiliza la comparacion del padre (por ID) y verifica que la clase sea exacta.
	 * @param obj El objeto a comparar.
	 * @return true si tienen el mismo ID y son de la misma clase.
	 */
	@Override
	public boolean equals(Object obj) {
		
		if (!super.equals(obj)) {
            return false;
		}
		if (getClass() != obj.getClass()) {
            return false;
        }
		return true;
	}
	/**
	 * /**
	 * Devuelve una representacion en texto de la plaza.
	 * @return String con el formato "PlazaSinCargador [InfoPlaza]".
	 */
	@Override
	public String toString() {
		return "PlazaConCargador [" +super.toString()+"]"+cargador.toString();
	}
}
