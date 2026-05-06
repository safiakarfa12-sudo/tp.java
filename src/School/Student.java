package School;



	public class Student extends Person {

	    private double grade;

	    // constructor
	    public Student(String name, int age, double grade) {
	        super(name, age); // استدعاء constructor تاع الأب
	        this.grade = grade;
	    }

	    // getter
	    public double getGrade() {
	        return grade;
	    }

	    // setter
	    public void setGrade(double grade) {
	        this.grade = grade;
	    }

	    // isPassed
	    public boolean isPassed() {
	        return grade >= 10;
	    }

	    // toString
	    @Override
	    public String toString() {
	        return super.toString() + ", Grade: " + grade;
	    }
	}
	


