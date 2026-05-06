package School;

public class Employee {


	    private String name;
	    private double salary;

	    // constructor
	    public Employee(String name, double salary) {
	        this.name = name;
	        this.salary = salary;
	    }

	    // getters
	    public String getName() {
	        return name;
	    }

	    public double getSalary() {
	        return salary;
	    }

	    // setters
	    public void setName(String name) {
	        this.name = name;
	    }

	    public void setSalary(double salary) {
	        this.salary = salary;
	    }

	    // toString
	    @Override
	    public String toString() {
	        return "Name: " + name + ", Salary: " + salary;
	    }
	}

	


