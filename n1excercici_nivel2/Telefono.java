package n1excercici_nivel2;

public class Telefono {
	private String marca;
	private String modelo;
	
	public Telefono(String marca, String modelo) {
		this.marca = marca;
		this.modelo = modelo;
	}
	
	public void llamar(String numTelefono) {
		System.out.println("Llamando al número: " + numTelefono);
	}


	
	
}
