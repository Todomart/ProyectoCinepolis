
public class Peliculas {

	private String titulo;
	private int sala;
	private boolean asientoOcp;
	private int numAsiento;

	// constructor vacio
	// constructor parametros
	public Peliculas(String titulo, int sala, boolean asientoOcp, int numAsiento) {
		this.titulo = titulo;
		this.sala = sala;
		this.asientoOcp = asientoOcp;
		this.numAsiento = numAsiento;
	}

	// constructor vacio
	public Peliculas() {

	}

	// metodo toString
	@Override
	public String toString() {
		return "Peliculas [titulo=" + titulo + ", Sala=" + sala + ", asientoOcp=" + asientoOcp + ", numAsiento="
				+ numAsiento + "]/n";
	}

	//GETTTES y SETTERS

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public int getSala() {
		return sala;
	}

	public void setSala(int sala) {
		this.sala = sala;
	}

	public boolean isAsientoOcp() {
		return asientoOcp;
	}

	public void setAsientoOcp(boolean asientoOcp) {
		this.asientoOcp = asientoOcp;
	}

	public int getNumAsiento() {
		return numAsiento;
	}

	public void setNumAsiento(int numAsiento) {
		this.numAsiento = numAsiento;
	}
	
	

	
	
	

}
