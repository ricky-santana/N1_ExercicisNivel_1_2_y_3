package n1excercici_nivel2;

public class SmartPhone extends Telefono implements Camara, Reloj {

	public SmartPhone(String marca, String modelo) {
		super(marca, modelo);
	}
	
	/* He querido usar dos interfaces de forma diferente.
	 * Una (Camara) de la forma clásica, solo declarando el método y sobreescribiendolo en la clase que lo implemente.
	 * Otra (Reloj) con un método default (ya que siempre imprime exáctamente lo mismo) así todas clases que implementen esta interfaz ya tendrá el método escrito.
	 */
	
	@Override
	public void fotografiar() {
		System.out.println("Se está haciendo una foto");
	}
	// No necesito incluir el metodo reloj, al ser default y haberlo "implementado" funcionará invocándolo desde el objeto SmartPhone
	

}
