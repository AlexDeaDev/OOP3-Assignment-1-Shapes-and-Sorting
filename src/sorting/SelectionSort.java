package sorting;

import java.util.Comparator;

public class SelectionSort<T> implements Sorting<T> {
	@Override
	public void sort(T[] array, Comparator<T> comparator) {
		int n = array.length;

		for (int i = 0; i < n - 1; i++) {
			int bestIndex = i;

			for (int j = i + 1; j < n; j++) {
				if (comparator.compare(array[bestIndex], array[j]) > 0) {
					bestIndex = j;
				}
			}

			swap(array, i, bestIndex);
		}
	}

	private void swap(T[] array, int i, int j) {
		T temp = array[i];
		array[i] = array[j];
		array[j] = temp;
	}
}