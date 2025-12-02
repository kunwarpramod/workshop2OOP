package workshop2;
//Hiearchial inheritance
class Animal{
	void sound() {
		System.out.println("This animal ooooo");
	}
	
}
class Dog extends Animal{
	void sound() {
		System.out.println("This barks ");
	}
	
	
}
class Cat extends Animal{
	void sound() {
		System.out.println("This meow");
	}
	
}
public class thirdie {
	public static void main(String[] args) {
		
		Dog a = new Dog();
		a.sound();
		Cat b = new Cat();
		b.sound();
		
	}
}
