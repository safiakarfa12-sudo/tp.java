package Shape;



	public class Rectangle extends Shape {

	    private double length;
	    private double width;

	    // constructor
	    public Rectangle(double length, double width) {
	        this.length = length;
	        this.width = width;
	    }

	    // area
	    @Override
	    public double area() {
	        return length * width;
	    }

	    // perimeter
	    @Override
	    public double perimeter() {
	        return 2 * (length + width);
	    }

	}

