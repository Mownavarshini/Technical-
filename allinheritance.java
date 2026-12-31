package inheritance;
class person{
	String name;
	int age;
	person(String name,int age){
		this.name;
		this.age;
	}
	
}
class employee extends person{
	int employeeid;
	double salary;
	employee(String name,int age,int employeeid,double salary){
		super(name.age);
		this.employeeid=employeeid;
		this.salary=salary;
		System.out.println("empoyee constructor called");
	}
	
}
class manager extends employee{
	String department;
	manager(String name,int age,int employeeid,double salary){
		super(name,age,employeeid,salary);//to call the constructor ts parent was employee
	}
	
	
}
public class allinheritance {
	public static void main(String[] args) {
		manager m=new manager();

	}

}
