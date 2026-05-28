package shapes;

public class Pyramid extends Shape
{

	private double side;

	public Pyramid(double height, double side) {
		super(height);
		this.side = side;
		// TODO Auto-generated constructor stub
	}
	public double getSide() {
		return side;
	}
	@Override
	public double calculateBaseArea() {
		return Math.pow(side, 2);
	}
	
	public double calculateVolume() {
		return ( 1.0 / 3.0 ) * calculateBaseArea() * height;
	}

}