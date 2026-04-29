package app;

import modelo.Empleado;
import modelo.Programador;

import java.util.ArrayList;
import java.io.FileWriter;
import java.io.IOException;

public class Main {

	public static void main(String[] args) {

		// Lista dinámica de empleados
		ArrayList<Empleado> plantilla = new ArrayList<>();

		// Cargar empleados
		cargarPlantilla(plantilla);
		System.out.println("Plantilla cargada correctamente.");

		try (FileWriter writer = new FileWriter("empleados_nomina.txt")){		

			// Recorrer lista
			for (Empleado emp : plantilla) {

				String detalles = emp.obtenerDetalles();

				// Escribir en archivo
				writer.write(detalles + "\n");
			}
		} catch (IOException e) {
			System.out.println("Error al escribir el archivo.");
		}
	}

	public static void cargarPlantilla(ArrayList<Empleado> lista) {

		lista.add(new Programador("Irene Lombardero", 500.0));
		lista.add(new Programador("Pepe Grillo", 400.0));
		lista.add(new Programador("Bill Gates", 1000.0));
	}
}
