package uva.poo.practica2.cargadores;

/**
 * Representa un cargador de tipo semirapido
 * @author jaiandr, jorglop.
 *
 */
public class CargadorSemiRapido extends Cargador{

	/**
	 * Construye un cargador semirapido con corriente alterna y potencia entre 3.7 kw y 22 kw
	 * @param id
	 * @param potenciaRecarga
	 * @param tarifaPorKWh
	 * @throws si la potencia es mayor a 22 kw
	 */
	public CargadorSemiRapido(String id, double potenciaRecarga, double tarifaPorKWh) {
		super(id, TipoCorriente.ALTERNA, potenciaRecarga, tarifaPorKWh);
		if(potenciaRecarga < 3.7 || potenciaRecarga > 22) {
			throw new IllegalArgumentException("La potencia de recarga de los cargadores semirapidos es siempre menor o igual a 22 kw y mayor o igual que 3.7 kw");
		}
	}
	@Override
	public String toString() {
		return "CargadorSemiRapido [" +super.toString()+"]";
	}
	@Override
	public CargadorSemiRapido clone() {
		return (CargadorSemiRapido) super.clone();
	}
	@Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!super.equals(obj)) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
      return true;
	}
	
}
