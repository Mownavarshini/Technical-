package oops;

public class studentdetails {
	

	

	    static class Student {
	        int rollNo;
	        String name;
	        int marks;

	        void display() {
	            System.out.println(rollNo);
	            System.out.println(name);
	            System.out.println(marks);
	        }
	    }

	    public static void main(String[] args) {
	        Student s=new Student();

	        s.rollNo=101;
	        s.name="Mowna";
	        s.marks=90;

	        s.display();
	    }
	}


