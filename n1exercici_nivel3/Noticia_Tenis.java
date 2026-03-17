package n1exercici_nivel3;

public class Noticia_Tenis extends Noticia{
	private String competicion;
	private String tenista;

	public Noticia_Tenis(String titular, String competicion, String tenista) {
		super(titular);
		this.competicion = competicion;
		this.tenista = tenista;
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
	public String getCompeticion() {
		return this.competicion;
	}
	public String getTenista() {
		return this.tenista;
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
	public void setCompeticion(String competicion) {
		this.competicion = competicion;
	}
	public void setTenista(String tenista) {
		this.tenista = tenista;
	}
	private boolean tenistaClaveOno(){
		return (this.tenista.equalsIgnoreCase("Federer") || this.tenista.equalsIgnoreCase("navidad") || this.tenista.equalsIgnoreCase("Djokovic"));
	}

	@Override
	public void calcularPutuacion() {
		int puntuacion = 4;
		puntuacion += (tenistaClaveOno())? 3: 0;
		super.setPuntuacion(puntuacion);
	}

	@Override
	public void calcularPrecio() {
		float precio = 150f;
		precio += (tenistaClaveOno())? 100: 0;
		super.setPrecio(precio);
		
	}

}
