package utilities;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import shapes.*;

public class FileParser {

	/**
	 * Reads the file containing data on shapes and returns an array of Shape objects from the file
	 * @param fileName Path of the file to be parsed
	 * @return Array of Shape objects
	 */
	
	public static Shape[] parseShapes(String fileName) {
		
		File file = new File(fileName);
		Shape[] shapesArray = null;
		int numShapes = 0;
		
		try (Scanner scanner = new Scanner(file)) {
			
			int currentIndex = 0;

			
			
			if (scanner.hasNextInt()) {
				
				numShapes = scanner.nextInt();
				shapesArray = new Shape[numShapes];
			}
			else {
				System.out.println("File formatting incorrect, please try again.");
				return null;
			}
			
			while (scanner.hasNext() && currentIndex < shapesArray.length) {
				
				String shapeName = scanner.next();
				double shapeHeight = scanner.nextDouble();
				double param = scanner.nextDouble();
				
				Shape newShape = createShape(shapeName, shapeHeight, param);
				
				if (newShape != null) {
					shapesArray[currentIndex] = newShape;
					currentIndex++;
				}
			}
		}
		catch (FileNotFoundException e) {
			System.out.println("Error: The file " + fileName + " was not found");
			e.printStackTrace();
		}
		System.out.println("Number of shapes parsed: " + String.valueOf(numShapes));
		return shapesArray;
	}
	
	/**
	 * Method for instantiating new shapes
	 * @param shapeName Name of shape from the file
	 * @param height Double of the height of the new shape
	 * @param param Double of either the side or the radius of the new shape
	 * @return
	 */
	public static Shape createShape(String shapeName, double height, double param) {
		
		switch ( shapeName.toLowerCase() ) {
		case "cone":
			return new Cone(height, param);
		case "cylinder":
			return new Cylinder(height, param);
		case "octagonalprism":
			return new OctagonalPrism(height, param);
		case "pentagonalprism":
			return new PentagonalPrism(height, param);
		case "pyramid":
			return new Pyramid(height, param);
		case "squareprism":
			return new SquarePrism(height, param);
		case "triangularprism":
			return new TriangularPrism(height, param);
		default:
			System.out.println("Error: Shape name not found");
			return null;
		}
	}
	
}
