package n1excericici_nivel1_1;

public abstract class Instrumento {
	private String nombre;
	private float precio;
	
	public Instrumento (String nombre, float precio) {
		this.nombre = nombre;
		this.precio = precio;
	}
	// Getters
	public String getNombre() {
		return this.nombre;
	}
	public float getPrecio() {
		return this.precio;
	}
	// Setters
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public void setPrecio(float precio) {
		this.precio = precio;
	}
	// Metodo propio abstracto
	public abstract void tocar();
	/* Hubiera sido más útil hacer un metodo no abstracto donde poder incluir:
	"Está sonando un instrumento de " y que las clases hijas sobre escriban esto añadiendo al final su nombre.*/
}