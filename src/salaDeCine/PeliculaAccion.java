package salaDeCine;

public class PeliculaAccion extends Pelicula {
	
	public PeliculaAccion(String titulo, int duracion, int edad) {
		super(titulo, duracion, edad);
	}
	
	public String mostrarSinopsis() {
		String sinopsis = "Sinopsis de pelicula de accion"+ '\n';
		sinopsis += "Titulo: " + super.getTitulo() + '\n';
		sinopsis += "Duracion en minutos: " + super.getDuracion() + '\n';
		sinopsis += "Edad minina: " + super.getEdad();
		return sinopsis;
		
	}

}
