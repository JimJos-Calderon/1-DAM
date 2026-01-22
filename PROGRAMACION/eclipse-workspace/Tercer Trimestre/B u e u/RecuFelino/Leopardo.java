package RecuFelino;

public class Leopardo extends Felino{

	private boolean peloManchado;
	private String habitat;
	
	public Leopardo(String esp, int ed, String color, boolean peloManchado, String habitat) {
		super(esp, ed, color);
		this.peloManchado = peloManchado;
		this.habitat = habitat;
	}
	
	 public Leopardo() {
	        this("Leopardo", 0, "Amarillo con manchas", true, "Sabana");
	    }

	public boolean isPeloManchado() {
		return peloManchado;
	}

	public void setPeloManchado(boolean peloManchado) {
		this.peloManchado = peloManchado;
	}

	public String getHabitat() {
		return habitat;
	}

	public void setHabitat(String habitat) {
		this.habitat = habitat;
	}

	@Override
	public String toString() {
		return super.toString()+ "Leopardo [peloManchado=" + peloManchado + ", habitat=" + habitat + "]";
	}
	
	
}
