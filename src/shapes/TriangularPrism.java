package shapes;

public class TriangularPrism extends Shape
{
	private double side;
	
	public TriangularPrism(double height, double side) {
		super(height);
		this.side = side;
	}

	@Override
	public double calculateBaseArea() {
		return (Math.pow(side, 2) * Math.sqrt(3)) / 4.0;
	}
	
	@Override
	public double calculateVolume() {
		return calculateBaseArea() * height;
	}
}