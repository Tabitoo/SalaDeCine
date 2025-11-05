package salaDeCine;

import java.util.Map;
import java.util.TreeMap;

public class SalaCine {
	
	private TreeMap<String, Butaca> butacas;
	private Pelicula peliculaActual;
	
	public SalaCine(String[] filas, int columnas) {
		this.butacas = new TreeMap<String, Butaca>();
		
		for(String fila: filas) {
			 for(int i = 0; i < columnas; i++) {
				 String name = fila + i;
				 this.butacas.put(name, new Butaca());
			 }
		}
	}
	
	public void cambiarPelicula(Pelicula pelicula) {
		this.peliculaActual = pelicula;
	}
	
	public TreeMap<String, Butaca> getButacas(){
		return butacas;
	}
	
	public int getTotalAsientos() {
		return butacas.size();
	}
	
	public Pelicula getPeliculaActual() {
		return this.peliculaActual;
	}
	
	public void mostrarButacas() {
        System.out.println("Estado de las butacas:");
        for (Map.Entry<String, Butaca> butaca : butacas.entrySet()) {
            String key = butaca.getKey();
            Butaca b = butaca.getValue();
            System.out.print(key + (b.getStatus() ? "[X] " : "[ ] "));
        }
        System.out.println();
    }
	
	public int contarAsientosOcupados() {
		int contador = 0;
		
		for(Butaca butaca: this.butacas.values()) {
			if(butaca.getStatus()) {
				contador++;
			}
		}
		
		return contador;
	}
	
	public boolean venderBoleto(String fila, int columna, int edad, String nombreComprador) {
		
		String nameButaca = fila + columna;
		
		if(this.getPeliculaActual().getEdad() > edad) {
			System.out.println("Tiro error en la verificacion de la edad");
			return false;
		}
		
		if(this.butacas.get(nameButaca) == null) {
			
			return false;
		}
		
		
		if(this.butacas.get(nameButaca).getStatus()) {
			return false;
		}
		
		this.butacas.get(nameButaca).ocupar(nombreComprador);
		
		
		return true;
		
	}
	
	
	public boolean liberarAsiento(String fila, int columna) {
		
		String nameButaca = fila + columna;
		
		if(this.butacas.get(nameButaca) != null) {
			this.butacas.get(nameButaca).liberar();
			return true;
		}
		return false;
	}
	
}
