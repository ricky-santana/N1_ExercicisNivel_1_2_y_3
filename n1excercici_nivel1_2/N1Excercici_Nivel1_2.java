package n1excercici_nivel1_2;

public class N1Excercici_Nivel1_2 {

	public static void main(String[] args) {
		Coche coche1 = new Coche ("Born", 2500);
		Coche coche2 = new Coche ("Formentor", 3500);
		
		// Invoco el método static sin instanciar ningún objeto de la clase Coche
		Coche.frenar();
		// Invoco acelerar del objeto coche1
		coche1.acelerar();
		// Puedo invocar también frenar desde el objeto
		coche1.frenar();
		
		System.out.println(coche1.getModelo()); // Devuelve formentor en ves de Born porque modelo es static.

	}

}
