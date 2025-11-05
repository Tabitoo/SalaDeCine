package candyBar;

import java.util.Comparator;

public class ComparatorPrecioBase implements Comparator<Producto> {
	

	
	 public int compare(Producto o1, Producto o2) {

        return Double.compare(o1.getPrecioBase(), o2.getPrecioBase());
    }

}
