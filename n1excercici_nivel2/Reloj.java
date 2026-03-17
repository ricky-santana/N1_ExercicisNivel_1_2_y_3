package n1excercici_nivel2;

public interface Reloj {
	default void alarma() {
		System.out.println("Está sonando la alarma");
	}
}
