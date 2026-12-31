package inheritance;
class Animal1{
	void eats() {
		System.out.println("animal eats");
	}
}
class Dog1 extends Animal1{
	void barks() {
		System.out.println("dog barks");
	}
}
class Puppy1 extends Animal1{
	void weeps() {
		System.out.println("puppy weeps");
	}
}
public class hierarchyinheritance {
	public static void main(String[] args) {
		Dog1 d=new Dog1();
		Puppy1 p=new Puppy1();
		d.eats();
		d.barks();
		p.eats();
		p.weeps();

	}

}
