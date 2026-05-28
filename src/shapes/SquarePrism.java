package shapes;

public class SquarePrism extends Shape {
	private double side;
	
	public SquarePrism(double height, double side) {
		super(height);
		this.side = side;
	}

	public double getRadius() {
		return side;
	}
	@Override
	public double calculateBaseArea() {
		return Math.pow(side, 2);
	}
	@Override
	public double calculateVolume() {
		return calculateBaseArea() * height;
	}
}