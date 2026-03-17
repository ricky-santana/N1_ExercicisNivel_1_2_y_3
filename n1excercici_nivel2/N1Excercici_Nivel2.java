package n1excercici_nivel2;

public class N1Excercici_Nivel2 {

	public static void main(String[] args) {
		SmartPhone iPhone17 = new SmartPhone("Appel", "iPhone");
		
		iPhone17.fotografiar(); // Usando el método sobreescrito de la interfaz Camara
		
		iPhone17.alarma(); // Usando el método default de la interfaz Reloj

	}

}
