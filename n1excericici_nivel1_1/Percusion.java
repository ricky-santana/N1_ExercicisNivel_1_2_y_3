package n1excericici_nivel1_1;

public class Percusion extends Instrumento {
	static {
		System.out.print("Clase percusión cargada");
	}
	public Percusion(String nombre, float precio) {
		super(nombre, precio);
		
	}
	public static String cargaEstatica() {
		return " de forma estática" + "\n_______\n";
	}
	@Override
	public void tocar() {
		System.out.println("\nEstá sonando un instrumento de percusión\n");
	}

}
