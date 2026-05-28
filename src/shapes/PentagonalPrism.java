package shapes;

public class PentagonalPrism extends Shape
{
		private double side;
		
		public PentagonalPrism(double height, double side) {
			super(height);
			this.side = side;
		}
		
		public double getSide() {
			return side;
		}
		
		@Override
		public double calculateBaseArea() {
			return (5 * Math.pow(side, 2) * Math.tan(Math.toRadians(54)) / 4.0);
		}
		
		public double calculateVolume() {
			return calculateBaseArea() * height;
		}
	}