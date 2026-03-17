package n1exercici_nivel3;

public class Noticia_Futbol extends Noticia{
	private String competicion;
	private String club;
	private String jugador;

	public Noticia_Futbol(String titular, String competicion, String club, String jugador) {
		super(titular);
		this.competicion = competicion;
		this.club = club;
		this.jugador = jugador;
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

	public String getClub() {
		return this.club;
	}

	public String getJugador() {
		return this.jugador;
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
	public void setClub(String club) {
		this.club = club;
	}
	public void setJugador(String jugador) {
		this.jugador = jugador;
	}
	
	// Creo estos métodos solo de la clase para facilitar cálculos y tener las clases "calcularPutuacion y calcularPrecio" más limpias.
	private boolean ligaCampeonesOno() {
		return (this.competicion.equalsIgnoreCase("liga de campeones"));
	}
	private boolean ligaOno() {
		return (this.competicion.equalsIgnoreCase("liga"));
	}
	
	private boolean ferranObenzema() {
		return (this.jugador.equalsIgnoreCase("ferran") || this.jugador.equalsIgnoreCase("benzema"));
	}
	private boolean barcaOmadrid() {
		return (this.club.equalsIgnoreCase("barça") || this.club.equalsIgnoreCase("madrid"));
	}
	
	@Override
	public void calcularPutuacion() {
		int puntuacion = 5;
		puntuacion += (ligaCampeonesOno())? 3: 0;
		puntuacion += (ligaOno())? 2: 0;
		puntuacion += (ferranObenzema())? 1: 0;
		puntuacion += (barcaOmadrid())? 1: 0;
		super.setPuntuacion(puntuacion);
		
	}
	@Override
	public void calcularPrecio() {
		float precio = 300f;
		precio += (ligaCampeonesOno())? 100: 0;
		precio += (ferranObenzema())? 50: 0;
		precio += (barcaOmadrid())? 100: 0;;
		super.setPrecio(precio);
	}

}
