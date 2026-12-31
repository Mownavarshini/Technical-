package inheritance;
class animal{  //superclass
	//variable(properties)
	//methods(behaviour)
	void eat() {
		System.out.println("Animal is eating");
	}
}
class dog extends animal{//it access the parent class using extends keyword(subclass)
	void bark() {
		System.out.println("dog is barking");
	}
	
}



public class single_inheritance {
	public static void main(String[] args) {
		dog d=new dog();
		d.eat();
		d.bark();
		

	}

}
