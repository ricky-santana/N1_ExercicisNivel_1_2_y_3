package n1exercici_nivel3;

public class Noticia_Baloncesto extends Noticia{
	private String competicion;
	private String club;

	public Noticia_Baloncesto(String titular, String competicion, String club) {
		super(titular);
		this.competicion = competicion;
		this.club = club;
		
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
		private boolean acbOno() {
			return (this.competicion.equalsIgnoreCase("acb"));
		}
		private boolean euroligaOno() {
			return (this.competicion.equalsIgnoreCase("euroliga"));
		}
		
		private boolean barcaOmadrid() {
			return (this.club.equalsIgnoreCase("barça") || this.club.equalsIgnoreCase("madrid"));
		}

	@Override
	public void calcularPutuacion() {
		int puntuacion = 4;
		puntuacion += (acbOno())? 2: 0; 
		puntuacion += (euroligaOno())? 3: 0; 
		puntuacion += (barcaOmadrid())? 1: 0;
		super.setPuntuacion(puntuacion);
	}

	@Override
	public void calcularPrecio() {
		float precio = 250f;
		precio += (euroligaOno())? 75: 0;
		precio += (barcaOmadrid())? 75: 0;
		super.setPrecio(precio);
	}

} 
