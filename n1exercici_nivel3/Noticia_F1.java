package n1exercici_nivel3;

public class Noticia_F1 extends Noticia{
	private String escuderia;
	public Noticia_F1(String titular, String escuderia) {
		super(titular);
		this.escuderia = escuderia;
	}
	// Getters
	public String getTitular() {
		return super.getTitular();
	}
	public String getTexto() {
		return super.getTexto();
	}
	public float getPuntuacion() {
		return super.getPuntuacion();
	}
	public float getPrecio() {
		return super.getPrecio();
	}
	public String getEscuderia() {
		return this.escuderia;
	}
	// Setters
	public void setTitular(String titular) {
		super.setTitular(titular);
	}
	public void setTexto(String texto) {
		super.setTexto(texto);
	}
	public void setPuntuacion(int puntuacion) {
		super.setPuntuacion(puntuacion);
	}
	public void setPrecio(float precio) {
		super.setPrecio(precio);
	}
	public void setEscuderia(String escuderia) {
		this.escuderia = escuderia;
	}
		
	private boolean ferrariOmercedes() {
		return (this.escuderia.equalsIgnoreCase("ferrari") || this.escuderia.equalsIgnoreCase("mercedes"));
	}

	@Override
	public void calcularPutuacion() {
		int puntuacion = 4;
		puntuacion += (ferrariOmercedes())? 2: 0;
		super.setPuntuacion(puntuacion);
	}

	@Override
	public void calcularPrecio() {
		float precio = 100f;
		precio += (ferrariOmercedes())? 50: 0;
		super.setPrecio(precio);
		
	}
}
