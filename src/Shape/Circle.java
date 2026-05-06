package Shape;



	public class Circle extends Shape {

	    private double radius;

	    // constructor
	    public Circle(double radius) {
	        this.radius = radius;
	    }

	    // area
	    @Override
	    public double area() {
	        return Math.PI * radius * radius;
	    }

	    // perimeter
	    @Override
	    public double perimeter() {
	        return 2 * Math.PI * radius;
	    }
	

	}

