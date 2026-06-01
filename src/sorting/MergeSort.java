package sorting;

import java.util.Comparator;

public class MergeSort<T> implements Sorting<T> {
	@Override
	public void sort(T[] array, Comparator<T> comparator) {
		mergeSort(array, 0, array.length - 1, comparator);
	}

	private void mergeSort(T[] array, int left, int right, Comparator<T> comparator) {
		if (left >= right) {
			return;
		}

		int mid = (left + right) / 2;

		mergeSort(array, left, mid, comparator);
		mergeSort(array, mid + 1, right, comparator);

		merge(array, left, mid, right, comparator);
	}

	@SuppressWarnings("unchecked")
	private void merge(T[] array, int left, int mid, int right, Comparator<T> comparator) {
		Object[] temp = new Object[right - left + 1];

		int i = left;
		int j = mid + 1;
		int k = 0;

		while (i <= mid && j <= right) {
			if (comparator.compare(array[i], array[j]) <= 0) {
				temp[k++] = array[i++];
			} else {
				temp[k++] = array[j++];
			}
		}

		while (i <= mid) {
			temp[k++] = array[i++];
		}

		while (j <= right) {
			temp[k++] = array[j++];
		}

		for (int x = 0; x < temp.length; x++) {
			array[left + x] = (T) temp[x];
		}
	}
}