package appDomain;

import java.util.Comparator;
import comparators.BaseAreaComparator;
import comparators.VolumeComparator;
import shapes.Shape;
import sorting.BubbleSort;
import sorting.HeapSort;
import sorting.InsertionSort;
import sorting.MergeSort;
import sorting.QuickSort;
import sorting.SelectionSort;
import sorting.Sorting;
import utilities.FileParser;

/**
 * Main driver
 */
public class AppDriver {

	private static final int PRINT_INTERVAL = 1000;

	/**
	 * starts program
	 * 
	 * @param args -f file, -t type, -s sort
	 */
	public static void main(String[] args) {
		String fileName = null;
		char compareType = '\0';
		char sortType = '\0';

		for (String argument : args) {
			if (argument.length() < 3) {
				printUsage("Invalid argument: " + argument);
				return;
			}

			String option = argument.substring(0, 2).toLowerCase();
			String value = argument.substring(2);

			if (option.equals("-f")) {
				fileName = value;
			} else if (option.equals("-t")) {
				compareType = value.toLowerCase().charAt(0);
			} else if (option.equals("-s")) {
				sortType = value.toLowerCase().charAt(0);
			} else {
				printUsage("Unknown option: " + argument);
				return;
			}
		}

		if (!argumentsAreValid(fileName, compareType, sortType)) {
			return;
		}

		Shape[] shapes = FileParser.parseShapes(fileName);

		if (shapes == null || shapes.length == 0) {
			System.out.println("No shapes were loaded. Please check the input file.");
			return;
		}

		Comparator<Shape> comparator = getComparator(compareType);
		Sorting<Shape> sorter = getSorter(sortType);

		System.out.println("Sorting file: " + fileName);
		System.out.println("Number of shapes: " + shapes.length);
		System.out.println("Comparison type: " + getCompareTypeName(compareType));
		System.out.println("Sorting algorithm: " + getSortTypeName(sortType));
		System.out.println();

		long startTime = System.nanoTime();
		sorter.sort(shapes, comparator);
		long endTime = System.nanoTime();

		double timeTaken = (endTime - startTime) / 1_000_000.0;

		printSortedShapes(shapes, compareType);

		System.out.printf("%s run time was: %.3f milliseconds%n", getSortTypeName(sortType), timeTaken);
	}

	/**
	 * check arguments
	 */
	private static boolean argumentsAreValid(String fileName, char compareType, char sortType) {
		if (fileName == null || fileName.trim().isEmpty()) {
			printUsage("Missing file argument.");
			return false;
		}

		if (compareType != 'h' && compareType != 'v' && compareType != 'a') {
			printUsage("Invalid compare type. Use h for height, v for volume, or a for base area.");
			return false;
		}

		if (sortType != 'b' && sortType != 's' && sortType != 'i'
				&& sortType != 'm' && sortType != 'q' && sortType != 'z') {
			printUsage("Invalid sort type. Use b, s, i, m, q, or z.");
			return false;
		}

		return true;
	}

	/**
	 * get compare type
	 */
	private static Comparator<Shape> getComparator(char compareType) {
		if (compareType == 'v') {
			return new VolumeComparator();
		}

		if (compareType == 'a') {
			return new BaseAreaComparator();
		}

		return new Comparator<Shape>() {
			@Override
			public int compare(Shape s1, Shape s2) {
				return s1.compareTo(s2);
			}
		};
	}

	/**
	 * get sort type
	 */
	private static Sorting<Shape> getSorter(char sortType) {
		switch (sortType) {
		case 'b':
			return new BubbleSort<Shape>();
		case 's':
			return new SelectionSort<Shape>();
		case 'i':
			return new InsertionSort<Shape>();
		case 'm':
			return new MergeSort<Shape>();
		case 'q':
			return new QuickSort<Shape>();
		case 'z':
			return new HeapSort<Shape>();
		default:
			return new BubbleSort<Shape>();
		}
	}

	/**
	 * print sorted values
	 */
	private static void printSortedShapes(Shape[] shapes, char compareType) {
		for (int i = 0; i < shapes.length; i++) {
			if (i == 0) {
				System.out.printf("First element is:\t%s%n", getShapeOutput(shapes[i], compareType));
			} else if (i == shapes.length - 1) {
				System.out.printf("Last element is:\t%s%n", getShapeOutput(shapes[i], compareType));
			} else if (i % PRINT_INTERVAL == 0) {
				System.out.printf("%d-th element:\t%s%n", i, getShapeOutput(shapes[i], compareType));
			}
		}
	}

	/**
	 * shape output by compare type
	 */
	private static String getShapeOutput(Shape shape, char compareType) {
		String shapeName = shape.getClass().getSimpleName();

		if (compareType == 'v') {
			return String.format("%s Volume: %f", shapeName, shape.calculateVolume());
		}

		if (compareType == 'a') {
			return String.format("%s Base Area: %f", shapeName, shape.calculateBaseArea());
		}

		return String.format("%s Height: %f", shapeName, shape.getHeight());
	}

	private static String getCompareTypeName(char compareType) {
		switch (compareType) {
		case 'v':
			return "Volume";
		case 'a':
			return "Base Area";
		default:
			return "Height";
		}
	}

	private static String getSortTypeName(char sortType) {
		switch (sortType) {
		case 'b':
			return "Bubble Sort";
		case 's':
			return "Selection Sort";
		case 'i':
			return "Insertion Sort";
		case 'm':
			return "Merge Sort";
		case 'q':
			return "Quick Sort";
		case 'z':
			return "Heap Sort";
		default:
			return "Unknown";
		}
	}

	/**
	 * print usage msg
	 */
	private static void printUsage(String message) {
		System.out.println(message);
		System.out.println("Usage: java -jar Sort.jar -ffile_name -tv -sb");
		System.out.println("-f file path, -t h/v/a, -s b/s/i/m/q/z");
	}
}
