package bank;

public class bankaccount {


	    // الخصائص (Attributes)
	    private String ownerName;
	    private double balance;

	    // Constructor
	    public bankaccount(String ownerName, double balance) {
	        this.ownerName = ownerName;
	        this.balance = balance;
	    }

	    // deposit
	    public void deposit(double amount) {
	        balance += amount;
	    }

	    // withdraw
	    public void withdraw(double amount) {
	        if (balance >= amount) {
	            balance -= amount;
	        } else {
	            System.out.println("Insufficient balance!");
	        }
	    }

	    // getters
	    public double getBalance() {
	        return balance;
	    }

	    public String getOwnerName() {
	        return ownerName;
	    }

	    // setters
	    public void setOwnerName(String name) {
	        this.ownerName = name;
	    }

	    public void setBalance(double balance) {
	        this.balance = balance;
	    }

	    // toString
	    public String toString() {
	        return "Owner: " + ownerName + ", Balance: " + balance;
	    }
	}

