package inheritance;
class Animal{
	void eat() {
		System.out.println("This animal eats");
	}
}
class Dog extends Animal{
	void bark(){
		System.out.println("dog barks");
	}
}
class puppy extends Dog{
	void weep() {
		System.out.println("puppy weeps");
	}
}

public class multilevelinheritanc2_animal {
	public static void main(String[] args) {
		puppy p=new puppy();
		p.weep();
		p.bark();
		p.eat();
	

	}

}
