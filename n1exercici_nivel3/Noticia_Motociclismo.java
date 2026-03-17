package n1exercici_nivel3;

public class Noticia_Motociclismo extends Noticia {
	private String equipo;

	public Noticia_Motociclismo(String titular, String equipo) {
		super(titular);
		this.equipo = equipo;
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
	public String getEsquipo() {
		return this.equipo;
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
	public void setEquipo(String equipo) {
		this.equipo = equipo;
	}
		
	private boolean hondaOyamaha() {
		return (this.equipo.equalsIgnoreCase("honda") || this.equipo.equalsIgnoreCase("yamaha"));
	}
	@Override
	public void calcularPutuacion() {
		int puntuacion = 3;
		puntuacion += (hondaOyamaha())? 3: 0;
		super.setPuntuacion(puntuacion);
	}

	@Override
	public void calcularPrecio() {
		float precio = 100f;
		precio += (hondaOyamaha())? 50: 0;
		super.setPrecio(precio);
	}

}
