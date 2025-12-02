package workshop2.superkeyword;

class Animals {
	Animals(){
		System.out.println("Animal created");
	}
}
class Dog extends Animals{
	Dog(){
		super();// calling the constructor of Animal
		System.out.println("Dog created");
	}
}
public class Fifthie {
	public static void main(String[] args ) {
		Dog a = new Dog();
		
	}

}
