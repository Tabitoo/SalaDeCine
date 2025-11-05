package candyBar;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.TreeSet;

import excepciones.LimiteAlcanzadoException;
import excepciones.ProductoDuplicadoException;
import excepciones.ProductoNoEncontradoException;

public class CandyBar {
	private TreeSet<Producto> productos;
	private Integer limiteProductos;
	
	public CandyBar(int limite) {
		this.productos = new TreeSet<Producto>();
		this.limiteProductos = limite;
		
	}

	public boolean agregarProducto(Producto producto) throws ProductoDuplicadoException, LimiteAlcanzadoException {
		
		if(productos.size() >= this.limiteProductos) {
			throw new LimiteAlcanzadoException("Se alcanzo el limite del inventario");
		}
		
		if(this.productos.add(producto)) {
			return true;
		}
		
		throw new ProductoDuplicadoException("Este producto ya se encuentra agregado");

	}

	public boolean eliminarProducto(String nombreABuscar) throws ProductoNoEncontradoException {
		Producto productoAeliminar = null;
		
		
		for(Producto p: productos) {
			if(p.getNombre().equalsIgnoreCase(nombreABuscar)) {
				productoAeliminar = p;
				break;
				
			}
		}
		
		if(productoAeliminar != null) {
			productos.remove(productoAeliminar);
			return true;
		}
		
		throw new ProductoNoEncontradoException("Producto no encontrado");
	
	}
	
	public List<Bebida> bebidasOrdenadas(){
		
		List<Bebida> bebidas = new ArrayList<Bebida>();

		
		for(Producto producto: this.productos) {
			if(producto instanceof  Bebida) {
				bebidas.add((Bebida) producto);
			}
		}
		
		
		bebidas.sort(new ComparatorPrecioBase());

		
		return bebidas;
		
	}
	
	public List<Snack> snacksOrdenadosPorNombre(){
		
		List<Snack> snacks = new ArrayList<Snack>();

		
		for(Producto producto: this.productos) {
			if(producto instanceof  Snack) {
				snacks.add((Snack) producto);
			}
		}
		
		
		snacks.sort(new ComparatorNombre());

		
		return snacks;
		
	}

	public TreeSet<Producto> obtenerInventario() {
		return this.productos;
	}
	
}