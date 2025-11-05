package candyBar;

import java.util.Comparator;

public class ComparatorNombre implements Comparator<Producto> {
	
	public int compare(Producto o1, Producto o2) {

        return o1.getNombre().compareTo(o2.getNombre());
    }

}
