package salaDeCine;

public abstract class Pelicula {
	
	private String titulo;
	private int duracion;
	private int edad;
    

    public Pelicula(String titulo, int duracion, int edad) {
        this.titulo = titulo;
        this.duracion = duracion;
        this.edad = edad;
    }

    public String getTitulo() {
        return titulo;
    }
    
    public int getDuracion() {
    	return duracion;
    }
    
    public int getEdad() {
    	return edad;
    }

   
    public void mostrarInfo() {
        System.out.println("Título: " + titulo);
        
    }

    public abstract String mostrarSinopsis();

}
