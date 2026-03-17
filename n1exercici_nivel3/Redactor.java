package n1exercici_nivel3;

import java.util.ArrayList;

public class Redactor {
	private final String nombre; // El enunciado no lo pone, pero tampoco tiene sentido que el nombre cambie
	private final String dni;
	private static float sueldo = 1500f; // Como todos los redactores DEBEN cambiar de sueldo a la vez, debe ser static
	private ArrayList<Noticia> noticias;
	
	public Redactor(String nombre, String dni) {
		this.nombre = nombre;
		this.dni = dni;
		this.noticias = new ArrayList<Noticia>();
	}
	
	// Getters
	
	public String getNombre() {
		return nombre;
	}

	public String getDni() {
		return dni;
	}

	public static float getSueldo() {
		return sueldo;
	}

	public ArrayList<Noticia> getNoticias() {
		return noticias;
	}
	
	// Setters

	public static void setSueldo(float sueldo) {
		Redactor.sueldo = sueldo; // En cuanto se haga un setSueldo todos los redactores pasaran a cobrar lo que se pase por parametro
	}

	public void setNoticias(ArrayList<Noticia> noticias) {
		this.noticias = noticias;
	}
	
	// Metodo propio para mostrar las noticias del redactor
	public String mostrarNoticias () {
		String respuesta = "Noticias del redactor " + this.nombre + ":\n";
		for(Noticia n : this.noticias) {
			respuesta += n.getTitular() + "\n";
		}
		respuesta += "____________\n";
		return respuesta;
	}
	
}
