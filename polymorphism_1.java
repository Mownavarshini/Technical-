package polymorphism;
class Animal3{
	void sound() {
		System.out.println("Animal makes sound");
	}
}
class Dog2 extends Animal3{
	void sound() {
		System.out.println("Dog barks");
	}
}
class cat extends Animal3{
	void sound() {
		System.out.println("Cat meow");
	}
}
public class polymorphism_1 {

	public static void main(String[] args) {		// TODO Auto-generated method stub
		Animal3 a ;
		a=new Dog2();
		a.sound();
		a=new cat();
		a.sound();
		
		

	}

}
