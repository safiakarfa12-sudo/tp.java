package bank;

public class testbankaccount {
	
	    public static void main(String[] args) {

	        // إنشاء حساب
	        bankaccount acc = new bankaccount("Ali", 1000);

	        // عرض المعلومات
	        System.out.println(acc);

	        // إيداع
	        acc.deposit(500);
	        System.out.println("After deposit: " + acc.getBalance());

	        // سحب
	        acc.withdraw(300);
	        System.out.println("After withdraw: " + acc.getBalance());

	        // تغيير الاسم
	        acc.setOwnerName("Ahmed");

	        // عرض نهائي
	        System.out.println(acc);
	    }
	}

