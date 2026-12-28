package oops;

public class parameterizedconstructor {


	    static class Employee {
	        int employeeId;
	        String name;
	        int salary;

	        Employee(int i,String n,int s) {
	            employeeId=i;
	            name=n;
	            salary=s;
	        }

	        void display() {
	            System.out.println(employeeId);
	            System.out.println(name);
	            System.out.println(salary);
	        }
	    }

	    public static void main(String[] args) {
	        Employee e=new Employee(101,"Arun",30000);
	        e.display();
	    }
	

}
