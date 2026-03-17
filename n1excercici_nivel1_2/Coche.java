package n1excercici_nivel1_2;

public class Coche {
	private static final String marca = "Cupra"; // solo se podrán construir objetos de la marca cupra
	
	private static String modelo; /* Podré pedir el modelo por parámetro aunque no tiene mucho sentido, si creo 1 objeto modelo "Born" 
									y luego un objeto 2 con otro modelo, ambos objeto aquirirán el valor del último "modelo"*/
	private final int potencia;
	
	public Coche (String modelo, int potencia) {
		this.modelo = modelo;
		this.potencia = potencia; // Una vez instanciada la clase coche, el valor potencia que le pase será constante dentro del objeto.
	}
	
	public String getModelo() {
		return this.modelo;
	}
	
	public static void frenar() {
		System.out.println("El vehículo está frenando");
	}
	public void acelerar() {
		System.out.println("El vehículo está acelerando");
	}

}
