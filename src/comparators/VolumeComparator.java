package comparators;

import java.util.*;
import shapes.Shape;

/**
 * Sort by volume descending
 */
public class VolumeComparator implements Comparator<Shape> {

	@Override
	public int compare(Shape s1, Shape s2) {
		// TODO Auto-generated method stub
		return Double.compare(s2.calculateVolume(), s1.calculateVolume());
	}
	

}
