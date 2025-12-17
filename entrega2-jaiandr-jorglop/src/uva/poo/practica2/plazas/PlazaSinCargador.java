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
	 * @param id identficador de la plaza sin cargador
	 * @param estado de la plaza
	 */
	public PlazaSinCargador(String id, EstadoPlaza estado) {
		super(id, estado);
	}
	
	/**
	 * Construye una plaza sin cargador pero con vehiculo
	 * El vehiculo debe ser a gasolina no puede ser electrico
	 * @param id identficador de la plaza sin cargador y con vehiculo
	 * @param estado de la plaza
	 * @param vehiculo vehiculo aparcado
	 * @throws IllegalArgumentException si el vehiculo es electrico porque en la plaza no hay cargador
	 */
	public PlazaSinCargador(String id, EstadoPlaza estado, Vehiculo vehiculo) {
		super(id,estado,vehiculo);
		if(vehiculo.esCocheElectrico() || vehiculo.esMotoElectrica()) {
			throw new IllegalArgumentException("El vehiculo debe ser a gasolina no puede ser electrico porque no hay cargador");
		}
	}
	/**
	 * Indica que la plaza no tiene cargador.
	 * @return false siempre.
	 */
	@Override
	public boolean tieneCargador() {
		return false;
	}
	/**
	 * Intenta obtener el cargador.
	 * @return Nunca devuelve valor.
	 * @throws IllegalArgumentException siempre, ya que no existe cargador.
	 */
	@Override
	public Cargador getCargador() {
		throw new IllegalArgumentException("Esto es una plaza sin cargador");
	}
	/**
	 * Intenta establecer un cargador.
	 * @param cargador El cargador a establecer.
	 * @throws IllegalArgumentException siempre, ya que esta plaza no admite cargador.
	 */
	@Override
	public void setCargador(Cargador cargador) {
		throw new IllegalArgumentException("Esto es una plaza sin cargador");
	}
	/**
	 * Establece el vehiculo aparcado en la plaza.
	 * Comprueba que el vehiculo no sea electrico antes de aparcarlo.
	 * @param vehiculo El vehiculo a aparcar (o null para liberar).
	 * @throws IllegalArgumentException si se intenta aparcar un vehiculo electrico.
	 */
	@Override
	public void setVehiculoAparcado(Vehiculo vehiculo) {
		if (vehiculo != null) { 
			if (vehiculo.esCocheElectrico() || vehiculo.esMotoElectrica()) {
				throw new IllegalArgumentException("No se puede aparcar un vehiculo electrico en una plaza sin cargador.");
			}
		}
		super.setVehiculoAparcado(vehiculo);
	}
	/**
	 * Calcula el pago del alquiler para vehiculos de combustion.
	 * Aplica un coste adicional basado en la recarga (combustible) del vehiculo.
	 * @param tasaAlquiler La tasa base del alquiler.
	 * @return El coste total del alquiler.
	 */
	@Override
	public double getPagoAlquiler(double tasaAlquiler) {
	    Vehiculo vehiculo = getVehiculoAparcado();
	    if (vehiculo == null) return tasaAlquiler;

	    double costeRecarga = 0;
	    costeRecarga = vehiculo.getRecarga() * 1.5;
	    return tasaAlquiler + costeRecarga;
	}
	/**
	 * Crea y devuelve una copia superficial de la plaza.
	 * @return Un nuevo objeto PlazaSinCargador.
	 */
	@Override
    public PlazaSinCargador clone() {
		return (PlazaSinCargador) super.clone();
	}
	/**
	 * Compara si esta plaza es igual a otro objeto.
	 * Verifica la igualdad de ID (en la clase padre) y que la clase sea exacta.
	 * @param obj El objeto a comparar.
	 * @return true si son iguales en ID y tipo, false en caso contrario.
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
	 * Devuelve una representacion en texto de la plaza.
	 * @return String con los detalles de la plaza sin cargador.
	 */
	@Override
	public String toString() {
		return "PlazaSinCargador [" +super.toString()+"]";
	}
}
