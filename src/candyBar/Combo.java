package candyBar;

public class Combo extends Producto{
	
	private Snack snack;
	private Bebida bebida;
	private double porcentajeDescuento; //Ej:  0.2
	
	public Combo(String nombre, Snack snack, Bebida bebida, double porcentajeDescuento, int stock) {	
		super(nombre, (snack.getPrecioBase() + bebida.getPrecioBase()) , stock);
		this.snack = snack;
		this.bebida = bebida;
		this.porcentajeDescuento = porcentajeDescuento;
	}

	@Override
	public double calcularPrecioFinal() {
		return precioBase - (precioBase * porcentajeDescuento);
		
	}
	
}
