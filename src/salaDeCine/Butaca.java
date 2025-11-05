package salaDeCine;

public class Butaca {
	
	private String nombre;
	private boolean status;
	
	public Butaca() {
		this.liberar();
	}
	
	
    public Butaca(String nombre, boolean status) {
        this.nombre = nombre;
        this.status = status;
    }

	
	public boolean isStatus() {
		return status;
	}
	
	
	public String getNombre() {
		return nombre;
	}
	
	public boolean getStatus() {
		return this.status;
	}
	
	public void liberar() {
		this.nombre = "";
		this.status = false;
	}
	
	public void ocupar(String nombre) {
		this.nombre = nombre;
		this.status = true;
		
	}
	

}
