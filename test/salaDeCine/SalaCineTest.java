package salaDeCine;

import static org.junit.Assert.*;

import org.junit.Test;

public class SalaCineTest {
	
	@Test
	public void queSePuedaCrearUnaButacaYasignarleQuienLoVaAusar() {
		Butaca newButaca = new Butaca("Nombre", true);

		assertEquals(newButaca.getNombre(), "Nombre");
		assertEquals(newButaca.isStatus(), true);
	}
	
	@Test
	public void queSepuedaCrearPeliculasDeDistintosGeneros() {
		Pelicula peliAccion = new PeliculaAccion("peli1", 2, 18);
		Pelicula peliDrama = new PeliculaDrama("peli1", 2, 18);
		
		assertNotNull(peliAccion);
		assertNotNull(peliDrama);
		
	}
	
	@Test
	public void queSePuedaCrearUnaSalaDeCineConSusFilasYColumnasDeButacas() {
		String[] filas = {"A", "B", "C", "D"};
		SalaCine room = new SalaCine(filas, 4);
		
	
		
		System.out.println(Abecedario.values()[0]);
		
		
		assertNotNull(room);
		
	}
	
	
	@Test
	public void queSePuedaAsignarUnaPeliculaAlaSala() {
		String[] filas = {"A", "B", "C", "D"};
		SalaCine room = new SalaCine(filas,4);
		Pelicula peliAccion = new PeliculaAccion("peli1", 2, 18);
		
		room.cambiarPelicula(peliAccion);
		
		assertEquals(room.getPeliculaActual().getTitulo(),"peli1");
	}
	
	
	@Test
	public void queSePuedaComprarUnBoleto() {
		
		String[] filas = {"A", "B", "C", "D"};
		SalaCine room = new SalaCine(filas,4);
		Pelicula peliAccion = new PeliculaAccion("peli1", 2, 18);
		
		room.cambiarPelicula(peliAccion);
		
		String fila = "A";
		int columna = 1;
		String nombreComprador = "comprador";
		int edad = 18;
		
		
		boolean exito = room.venderBoleto(fila, columna, edad, nombreComprador);
		
		room.mostrarButacas();
		
		
		assertTrue(exito);
		
		
	}
	
	@Test
	public void queNoSePuedaComprarUnBoletoSiNoSeCumpleLaEdad() {
		String[] filas = {"A", "B", "C", "D"};
		SalaCine room = new SalaCine(filas,4);
		Pelicula peliAccion = new PeliculaAccion("peli1", 2, 18);
		
		room.cambiarPelicula(peliAccion);
		
		String fila = "A";
		int columna = 2;
		String nombreComprador = "comprador";
		int edad = 16;
		
		
		boolean exito = room.venderBoleto(fila, columna, edad, nombreComprador);
		
		room.mostrarButacas();
		
		
		assertFalse(exito);
		
	}
	
	@Test
	public void queNoSePuedaComprarUnBoletoSiLaButacaYaEstaOcupada() {
		String[] filas = {"A", "B", "C", "D"};
		SalaCine room = new SalaCine(filas,4);
		Pelicula peliAccion = new PeliculaAccion("peli1", 2, 18);
		
		room.cambiarPelicula(peliAccion);
		
		int fila = 1;
		int columna = 2;
		String nombreComprador = "comprador";
		int edad = 18;
		
		
		String nombreComprador2 = "comprador";
		
		boolean exito = room.venderBoleto("A", columna, edad, nombreComprador);
		boolean exito2 = room.venderBoleto("A", columna, edad, nombreComprador2);
		
		
		assertTrue(exito);
		assertFalse(exito2);
		
	}

}
