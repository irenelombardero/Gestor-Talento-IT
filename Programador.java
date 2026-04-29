package modelo;

public class Programador extends Empleado {

	private double bono;
	
	//Sueldo fijo
	private final double SUELDO_BASE = 1250.0;

	// Constructor completo
	public Programador(String nombre, double bono) {
		super(nombre);
		this.bono = bono;
	}

	public double getBono() {
		return bono;
	}

	public void setBono(double bono) {
		this.bono = bono;
	}

	// Sobrescritura del método abstracto
	@Override
	public String obtenerDetalles() {
		double sueldoFinal = SUELDO_BASE + bono;

		return "Programador: " + getNombre() + " - Sueldo: " + sueldoFinal + " €";
	}
}