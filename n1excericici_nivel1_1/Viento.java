package n1excericici_nivel1_1;

public class Viento extends Instrumento{
	static {
		System.out.print("Clase viento cargada");
	}
	public Viento(String nombre, float precio) {
		super(nombre, precio);
		
	}
	public static String cargaEstatica() {
		return " de forma estática" + "\n_______\n";
	}
	@Override
	public void tocar() {
		System.out.println("Está sonando un instrumento de viento");
	}

}
