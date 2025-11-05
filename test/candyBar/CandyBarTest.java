package candyBar;

import static org.junit.Assert.*;

import java.util.List;

import org.junit.Before;
import org.junit.Test;

import candyBar.Bebida;
import candyBar.CandyBar;
import candyBar.Contenedor;
import candyBar.Producto;
import candyBar.Snack;
import candyBar.Tamano;
import excepciones.LimiteAlcanzadoException;
import excepciones.ProductoDuplicadoException;
import excepciones.ProductoNoEncontradoException;

public class CandyBarTest {

	  	private CandyBar candyBar;
	    private Snack palomitas;
	    private Bebida refresco;

	    @Before
	    public void setUp() {
	        candyBar = new CandyBar(5);
	        palomitas = new Snack("Palomitas", 5.0, Tamano.MEDIANO, 10);
	        refresco = new Bebida("Refresco", 3.0, Contenedor.VASO, 15);
	    }

	    @Test
	    public void testAgregarProducto() throws ProductoDuplicadoException, LimiteAlcanzadoException {
	        assertTrue(candyBar.agregarProducto(palomitas));
	        assertEquals(1, contarProductosEnInventario());

	        assertTrue(candyBar.agregarProducto(refresco));
	        assertEquals(2, contarProductosEnInventario());

	    }

	    @Test
	    public void testEliminarProductoExistente() throws ProductoDuplicadoException, ProductoNoEncontradoException, LimiteAlcanzadoException {
	        candyBar.agregarProducto(palomitas);
	        candyBar.agregarProducto(refresco);

	        boolean eliminado = candyBar.eliminarProducto("Palomitas");
	        assertTrue(eliminado);
	        assertEquals(1, contarProductosEnInventario());
	    }

	    @Test(expected = ProductoNoEncontradoException.class)
	    public void testEliminarProductoNoExistente() throws ProductoDuplicadoException, ProductoNoEncontradoException, LimiteAlcanzadoException {
	        candyBar.agregarProducto(palomitas);

	        candyBar.eliminarProducto("Chocolate");
	        
	    }

	    @Test(expected = LimiteAlcanzadoException.class)
	    public void testInventarioLleno() throws ProductoDuplicadoException, LimiteAlcanzadoException {
	        for (int i = 0; i < 5; i++) {
	            candyBar.agregarProducto(new Snack("Snack " + i, 1.0, Tamano.MEDIANO, 5 + i));
	        }

	        
	        candyBar.agregarProducto(new Snack("Snack Extra", 1.0, Tamano.MEDIANO, 3));
	     
	    }
	    
	    @Test
	    public void testOrdenarBebidasPorPrecio() throws ProductoDuplicadoException, LimiteAlcanzadoException {
	    	Producto bebida1 = new Bebida("Refresco", 10.0, Contenedor.VASO, 15);
	    	Producto bebida2 = new Bebida("Refresco", 8.0, Contenedor.VASO, 18);
	    	Producto bebida3 = new Bebida("Refresco", 3.0, Contenedor.VASO, 19);
	    	
	    	candyBar.agregarProducto(bebida1);
	    	candyBar.agregarProducto(bebida2);
	    	candyBar.agregarProducto(bebida3);
	    	
	    	List<Bebida> bebidas = candyBar.bebidasOrdenadas();
	    		
	    	assertEquals(bebida3, bebidas.get(0));
	    	assertEquals(bebida2, bebidas.get(1));
	    	assertEquals(bebida1, bebidas.get(2));
	    }
	    
	    @Test
	    public void testOrdenarSnackPorNombre() throws ProductoDuplicadoException, LimiteAlcanzadoException {
	    	Producto snack1 = new Snack("caramelo", 10.0, Tamano.PEQUENO, 15);
	    	Producto snack2 = new Snack("batata frita", 8.0, Tamano.MEDIANO, 18);
	    	Producto snack3 = new Snack("alfajor", 3.0, Tamano.GRANDE, 19);
	    	
	    	candyBar.agregarProducto(snack1);
	    	candyBar.agregarProducto(snack2);
	    	candyBar.agregarProducto(snack3);
	    	
	    	List<Snack> snacks = candyBar.snacksOrdenadosPorNombre();
	    		
	    	assertEquals(snack3, snacks.get(0));
	    	assertEquals(snack2, snacks.get(1));
	    	assertEquals(snack1, snacks.get(2));
	    }

	    private int contarProductosEnInventario() {
	        int count = 0;
	        for (Producto p : candyBar.obtenerInventario()) {
	            if (p != null) {
	                count++;
	            }
	        }
	        return count;
	    }
	    
	    

}
