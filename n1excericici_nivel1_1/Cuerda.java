package n1excericici_nivel1_1;

public class Cuerda extends Instrumento {
	static {
		System.out.print("Clase cuerda cargada");
	}

	public Cuerda(String nombre, float precio) {
		super(nombre, precio);
		
	}
	public static String cargaEstatica() {
		return " de forma estática" + "\n_______\n";
	}
	
	@Override
	public void tocar() {
		System.out.println("\nEstá sonando un instrumento de cuerda\n");
	}

}
