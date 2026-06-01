package sorting;

import java.util.Comparator;

public class QuickSort<T> implements Sorting<T> {
	@Override
	public void sort(T[] array, Comparator<T> comparator) {
		quickSort(array, 0, array.length - 1, comparator);
	}

	private void quickSort(T[] array, int left, int right, Comparator<T> comparator) {
		if (left >= right) {
			return;
		}

		int pivotIndex = medianOfThree(array, left, right, comparator);

		swap(array, pivotIndex, right);

		int partition = partition(array, left, right, comparator);

		quickSort(array, left, partition - 1, comparator);
		quickSort(array, partition + 1, right, comparator);
	}

	private int partition(T[] array, int left, int right, Comparator<T> comparator) {
		T pivot = array[right];

		int i = left - 1;

		for (int j = left; j < right; j++) {
			if (comparator.compare(array[j], pivot) <= 0) {
				i++;
				swap(array, i, j);
			}
		}

		swap(array, i + 1, right);

		return i + 1;
	}

	private int medianOfThree(T[] array, int left, int right, Comparator<T> comparator) {
		int middle = (left + right) / 2;

		if (comparator.compare(array[left], array[middle]) > 0) {
			swap(array, left, middle);
		}

		if (comparator.compare(array[left], array[right]) > 0) {
			swap(array, left, right);
		}

		if (comparator.compare(array[middle], array[right]) > 0) {
			swap(array, middle, right);
		}

		return middle;
	}

	private void swap(T[] array, int i, int j) {
		T temp = array[i];
		array[i] = array[j];
		array[j] = temp;
	}
}