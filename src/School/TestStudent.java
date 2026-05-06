package School;

public class TestStudent {

	
	    public static void main(String[] args) {

	        // إنشاء طالب
	        Student s = new Student("Ali", 20, 12.5);

	        // عرض المعلومات
	        System.out.println(s);

	        // هل نجح؟
	        if (s.isPassed()) {
	            System.out.println("Student Passed");
	        } else {
	            System.out.println("Student Failed");
	        }
	    }
	

	}


