package sorting;

import java.util.Comparator;

/**
 * Generic sorting interface
 * 
 * @param <T> Type being sorted
 */
public interface Sorting<T> {
	void sort(T[] array, Comparator<T> comparator);
}
