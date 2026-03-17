package n1excericici_nivel1_1;

public class N1Excercici_Nivel1_1 {

	public static void main(String[] args) {
		// Carga instanciando clase
		Cuerda instrumento_de_cuerda = new Cuerda("Instrumento de cuerda", 200f);
		instrumento_de_cuerda.tocar();
		
		
		// Carga estática sin instanciar, solo llamando al método sin crear objeto de la clase Viento.
		System.out.println(Viento.cargaEstatica());
		
		// Al hacer ambas solo carga 1 vez y por eso no vuelve a escribir "Clase cargada" del método static que está justo antes del constructor.
		Percusion instrumento_de_percusion = new Percusion("Instrumento de percusion", 250f);
		System.out.println(Percusion.cargaEstatica());
		instrumento_de_percusion.tocar();
	}

}
