package oops;

public class employeedetails {
	    static class Employee {
	        int employeeId;
	        String employeeName;
	        int salary;

	        void display() {
	            System.out.println(employeeId);
	            System.out.println(employeeName);
	            System.out.println(salary);
	        }
	    }

	    public static void main(String[] args) {
	        Employee e1=new Employee();
	        Employee e2=new Employee();

	        e1.employeeId=101;
	        e1.employeeName="Arun";
	        e1.salary=30000;

	        e2.employeeId=102;
	        e2.employeeName="Shri";
	        e2.salary=40000;

	        e1.display();
	        e2.display();
	    }
	

}
