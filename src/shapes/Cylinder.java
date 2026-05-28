package shapes;

public class Cylinder extends Shape {
	private double radius;
	
	public Cylinder(double height, double radius) {
		super(height);
		this.radius = radius;
	}

	public double getRadius() {
		return radius;
	}
	@Override
	public double calculateBaseArea() {
		return Math.PI * Math.pow(radius, 2);
	}
	@Override
	public double calculateVolume() {
		return calculateBaseArea() * height;
	}
}