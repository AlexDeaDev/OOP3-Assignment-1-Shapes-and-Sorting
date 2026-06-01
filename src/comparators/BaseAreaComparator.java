package comparators;

import java.util.*;
import shapes.Shape;

/**
 * Sort by base are descending
 */
public class BaseAreaComparator implements Comparator<Shape>{

	@Override
	public int compare(Shape s1, Shape s2) {
		return Double.compare(s2.calculateBaseArea(), s1.calculateBaseArea());
	}
}
