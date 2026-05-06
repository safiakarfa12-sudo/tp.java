package Shape;

public class TestShape {


	    public static void main(String[] args) {

	        // إنشاء الأشكال
	        Rectangle r = new Rectangle(5, 3);
	        Circle c = new Circle(2.5);

	        // Rectangle
	        System.out.println("Rectangle Area: " + r.area());
	        System.out.println("Rectangle Perimeter: " + r.perimeter());

	        // Circle
	        System.out.println("Circle Area: " + c.area());
	        System.out.println("Circle Perimeter: " + c.perimeter());
	    }
	

	}


