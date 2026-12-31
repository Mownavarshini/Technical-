package inheritance;
class A{
	int one =2;
}
class B extends A{
	int two=2;
	
}
class C extends B{
	int three=3;
}
public class multilevelinheritance{
	public static void main(String[]args) {
		C ob1=new C();
		System.out.println(ob1.three);
		System.out.println(ob1.two);
}
	
	
	
}