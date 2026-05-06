package School;



	public class Manager extends Employee {

	    private double bonus;

	    // constructor
	    public Manager(String name, double salary, double bonus) {
	        super(name, salary); // استدعاء constructor الأب
	        this.bonus = bonus;
	    }

	    // getter
	    public double getBonus() {
	        return bonus;
	    }

	    // setter
	    public void setBonus(double bonus) {
	        this.bonus = bonus;
	    }

	    // total salary
	    public double getTotalSalary() {
	        return getSalary() + bonus;
	    }

	    // toString
	    @Override
	    public String toString() {
	        return super.toString() +
	               ", Bonus: " + bonus +
	               ", Total Salary: " + getTotalSalary();
	    }
	}