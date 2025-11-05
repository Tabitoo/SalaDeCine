package candyBar;

import java.util.Objects;

public abstract class Producto implements Comparable<Producto> {
	
	String nombre;
	double precioBase;
	Integer Stock;
	
	protected abstract double calcularPrecioFinal();
	
	public Producto(String nombre, double precioBase, int stock) {
		this.nombre = nombre;
		this.precioBase = precioBase;
		Stock = stock;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public double getPrecioBase() {
		return precioBase;
	}

	public void setPrecioBase(double precioBase) {
		this.precioBase = precioBase;
	}

	public Integer getStock() {
		return Stock;
	}

	public void setStock(int stock) {
		Stock = stock;
	}

	
	@Override
	public int compareTo(Producto obj) {
		
		return Integer.compare(this.Stock, obj.getStock());

	}
	
	@Override
	public int hashCode() {
		return Objects.hash(Stock, nombre, precioBase);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Producto other = (Producto) obj;
		return Stock == other.Stock && Objects.equals(nombre, other.nombre)
				&& Double.doubleToLongBits(precioBase) == Double.doubleToLongBits(other.precioBase);
	}

	
	
	
	

}
