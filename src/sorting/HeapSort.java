package sorting;

import java.util.Comparator;

public class HeapSort<T> implements Sorting<T> {
	@Override
	public void sort(T[] array, Comparator<T> comparator) {
		int n = array.length;

		for (int i = n / 2 - 1; i >= 0; i--) {
			heapify(array, n, i, comparator);
		}

		for (int i = n - 1; i > 0; i--) {
			swap(array, 0, i);

			heapify(array, i, 0, comparator);
		}
	}

	private void heapify(T[] array, int size, int root, Comparator<T> comparator) {
		int largest = root;

		int left = 2 * root + 1;
		int right = 2 * root + 2;

		if (left < size && comparator.compare(array[left], array[largest]) > 0) {
			largest = left;
		}

		if (right < size && comparator.compare(array[right], array[largest]) > 0) {
			largest = right;
		}

		if (largest != root) {
			swap(array, root, largest);

			heapify(array, size, largest, comparator);
		}
	}

	private void swap(T[] array, int i, int j) {
		T temp = array[i];
		array[i] = array[j];
		array[j] = temp;
	}
}