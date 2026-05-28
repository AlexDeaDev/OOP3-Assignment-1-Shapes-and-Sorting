package shapes;

public class OctagonalPrism extends Shape
{
	private double side;
	
	public OctagonalPrism(double height, double side) {
		super(height);
		this.side = side;
	}
	
	public double getSide() {
		return side;
	}
	
	@Override
	public double calculateBaseArea() {
		return 2 * (1 + Math.sqrt(2)) * Math.pow(side, 2);
	}
	
	public double calculateVolume() {
		return calculateBaseArea() * height;
	}
}
