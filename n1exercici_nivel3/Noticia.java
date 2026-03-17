package n1exercici_nivel3;

public abstract class Noticia {
/*Las noticias deben tener un titular, un texto, una puntuación y un precio. En el momento de crearse, el texto debe estar vacío.*/
	private String titular;
	private String texto;
	private int puntuacion;
	private float precio;
	
	public Noticia(String titular) {
		this.titular = titular;
		this.texto = " ";
	}
	// Getters
	public String getTitular() {
		return this.titular;
	}

	public String getTexto() {
		return this.texto;
	}
	 
	public float getPuntuacion() {
		return this.puntuacion;
	}
	public float getPrecio() {
		return this.precio;
	}
	// Setters
	public void setTitular(String titular) {
		this.titular = titular;
	}
	public void setTexto(String texto) {
		this.texto = texto;
	}
	 
	public void setPuntuacion(int puntuacion) {
		this.puntuacion = puntuacion;
	}
	public void setPrecio(float precio) {
		this.precio = precio;
	}
	// Metodos propios
	public abstract void calcularPutuacion();
	

	public abstract void calcularPrecio();
}
