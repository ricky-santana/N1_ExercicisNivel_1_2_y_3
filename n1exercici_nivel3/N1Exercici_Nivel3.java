package n1exercici_nivel3;
import java.util.ArrayList;
import java.util.Scanner;

public class N1Exercici_Nivel3 {
	static ArrayList<Redactor> redactores = new ArrayList<Redactor>();
	static Scanner entrada = new Scanner(System.in);
	public static void main(String[] args) {
		byte menu = 0;
		String respuesta = "";
		String nombre = "";
		String dni = "";
		String titular = "";
		int id = 0;
		int idNoticia = 0;
		
		// Banco de pruebas
		redactores.add(new Redactor ("juanita","12A"));
		redactores.get(0).getNoticias().add(new Noticia_Futbol("El barcelona arrasa y gana la sexta", "Liga de campeones", "Barça", "Ferran"));
		
		
		while (menu != 8) {
			System.out.println("Qué desea hacer?\n"
					+ "1. Introducir redactor\n"
					+ "2. Eliminar redactor\n"
					+ "3. Introducir noticia a un redactor\n"
					+ "4. Eliminar noticia\n"
					+ "5. Mostrar todas las noticias de un redactor\n"
					+ "6. Calcular puntuacion de una noticia\n"
					+ "7. Calcular precio de una noticia\n"
					+ "8. salir.\n");
			menu = entrada.nextByte();
			
			switch (menu) {
			// En este menu, comprobaré si el redactor existe y si la noticia existe cuando proceda.
			case 1:
				System.out.println("Introduce el nombre del redactor");
				nombre = entrada.next();
				System.out.println("Introduce el DNI del redactor");
				dni = entrada.next();
				id = buscarRedactor(dni);
				if (id == -1) {
					redactores.add(new Redactor(nombre, dni));
					respuesta = "Redactor " + nombre + " añadido correctamente";
				} else {
				respuesta = "Ya existe un redactor con ese DNI";
				}
				break;
			case 2:
				System.out.println("Introduce el DNI del redactor");
				dni = entrada.next();
				id = buscarRedactor(dni);
				if (id != -1) {
					respuesta = "Redactor " + redactores.get(id).getNombre() + " eliminado correctamente";
					redactores.remove(id);
				} else {
				respuesta = "No existe ningún redactor con ese DNI";
				}
				break;
			case 3:
				System.out.println("Introduce el DNI del redactor al que quieres asignarle la noticia"); 
				dni = entrada.next();
				id = buscarRedactor(dni);
				if (id != -1) {
					redactores.get(id).getNoticias().add((introducirNoticia()));
					respuesta = "Noticia añadida al redactor " + redactores.get(id).getNombre();
				} else {
				respuesta = "No existe ningún redactor con ese DNI";
				}
				break;
			case 4:
				System.out.println("Introduce el DNI del redactor");
				dni = entrada.next();
				entrada.nextLine();
				id = buscarRedactor(dni);
				if (id != -1) {
					System.out.println("Introduce el titular de la noticia");
					titular = entrada.nextLine();
					idNoticia = buscarNoticia(id, titular);
						if (idNoticia != -1) {
							respuesta = ("Noticia " + redactores.get(id).getNoticias().get(idNoticia).getTitular() + " eliminada correctamente");
							redactores.get(id).getNoticias().remove(idNoticia);
						} else {
							respuesta = "No existe esa noticia";
						}
				} else {
				respuesta = "No existe ningún redactor con ese DNI";
				}
				break;
			case 5:
				System.out.println("Introduce el DNI del redactor");
				dni = entrada.next();
				id = buscarRedactor(dni);
				if (id != -1) {
					respuesta = redactores.get(id).mostrarNoticias();
				} else {
				respuesta = "No existe un redactor con ese DNI";
				}
				break;
			case 6:
				System.out.println("De qué redactor es la noticia, introduce el DNI");
				dni = entrada.next();
				entrada.nextLine();
				id = buscarRedactor(dni);
				if (id != -1) {
					System.out.println("Introduce el titular de la noticia");
					titular = entrada.nextLine();
					idNoticia = buscarNoticia(id, titular);
					if (idNoticia != -1) {
						redactores.get(id).getNoticias().get(idNoticia).calcularPutuacion();
						respuesta = "Puntuación: " + redactores.get(id).getNoticias().get(idNoticia).getPuntuacion();
					} else {
						respuesta = "No existe esa noticia";
					}
				} else {
				respuesta = "No existe un redactor con ese DNI";
				}
				break;
			case 7:
				System.out.println("De qué redactor es la noticia, introduce el DNI");
				dni = entrada.next();
				entrada.nextLine();
				id = buscarRedactor(dni);
				if (id != -1) {
					System.out.println("Introduce el titular de la noticia");
					titular = entrada.nextLine();
					idNoticia = buscarNoticia(id, titular);
					if (idNoticia != -1) {
						redactores.get(id).getNoticias().get(idNoticia).calcularPrecio();
						respuesta = "Precio: " + redactores.get(id).getNoticias().get(idNoticia).getPrecio();
					} else {
						respuesta = "No existe esa noticia";
					}
				} else {
				respuesta = "No existe un redactor con ese DNI";
				}
				break;
			case 8:
				respuesta = "ADIOS!";
				break;
			default:
				respuesta = "Debes introducir un numero entre 1 y 8";	
			}
			System.out.println(respuesta + "\n___________\n");
			
		}
		

	}
	public static int buscarRedactor (String dni) {
		int id = -1;
		int i = 0;
		while (id == -1 && i < redactores.size()) {
			id = (redactores.get(i).getDni().equalsIgnoreCase(dni))? i:id;
			i++;
		}
		return id;
	}
	
	// Se que no es recomendable hacer prints ni pedir entradas en un metodo, pero decidi hacerlo para no sobrecargar el menu del main. 
	public static Noticia introducirNoticia() { 
		Noticia noticiaIntroducida = null;
		byte menu = 0;
		String titular = "";
		String competicion = "";
		String club = "";
		String jugador = "";
		String tenista = "";
		String escuderia = "";
		String equipo = "";
		while (menu ==0) {
			System.out.println("Qué tipo de noticia quieres introducir\n"
					+ "1. Futbol\n"
					+ "2. Baloncesto\n"
					+ "3. Tenis\n"
					+ "4. F1\n"
					+ "5. Motos\n");
			menu = entrada.nextByte();
			entrada.nextLine();
			switch(menu) {
			case 1: 
				System.out.println("Introduce el titular de la noticia");
				titular = entrada.nextLine();
				System.out.println("Introduce la competicion de la noticia");
				competicion = entrada.nextLine(); 
				System.out.println("Introduce el club de la noticia");
				club = entrada.nextLine(); 
				System.out.println("Introduce el jugador de la noticia");
				jugador = entrada.nextLine();
				noticiaIntroducida = new Noticia_Futbol (titular, competicion, club,jugador);
				break;
			case 2:
				System.out.println("Introduce el titular de la noticia");
				titular = entrada.nextLine();
				System.out.println("Introduce la competicion de la noticia");
				competicion = entrada.nextLine(); 
				System.out.println("Introduce el club de la noticia");
				club = entrada.nextLine(); 
				noticiaIntroducida = new Noticia_Baloncesto (titular, competicion, club);
				break;
			case 3:
				System.out.println("Introduce el titular de la noticia");
				titular = entrada.nextLine();
				System.out.println("Introduce la competicion de la noticia");
				competicion = entrada.nextLine(); 
				System.out.println("Introduce el tenista de la noticia");
				tenista = entrada.nextLine();
				noticiaIntroducida = new Noticia_Tenis (titular, competicion, tenista);
				break;
			case 4:
				System.out.println("Introduce el titular de la noticia");
				titular = entrada.nextLine();
				System.out.println("Introduce la escudería");
				escuderia = entrada.nextLine();
				noticiaIntroducida = new Noticia_F1 (titular, escuderia);
				break;
			case 5: 
				System.out.println("Introduce el titular de la noticia");
				titular = entrada.nextLine();
				System.out.println("Introduce el equipo ");
				equipo = entrada.nextLine(); 
				noticiaIntroducida = new Noticia_Motociclismo (titular, equipo);
				break;
			default:
				System.out.println("Introduce un numero del 1 al 5");
				menu = 0;
					
			}
		}
		return noticiaIntroducida;
	}
	
	public static int buscarNoticia (int idRedactor, String titular) {
		int id = -1;
		int i = 0;
		while (id == -1 && i < redactores.get(idRedactor).getNoticias().size()) {
			id = (redactores.get(idRedactor).getNoticias().get(i).getTitular().equalsIgnoreCase(titular))? i: id;
			i++;
		}
		return id;
	}

}
