package shapes;

public class Cone extends Shape
{

	private double radius;

	public Cone(double height, double radius) {
		super(height);
		this.radius = radius;
		// TODO Auto-generated constructor stub
	}
	public double getRadius() {
		return radius;
	}
	@Override
	public double calculateBaseArea() {
		return Math.PI * Math.pow(radius, 2);
	}
	
	public double calculateVolume() {
		return ( 1.0 / 3.0 ) * calculateBaseArea() * height;
	}

}