package workshop2;
//Hybrid
interface Flyable {
	void fly();
		
	
}
class BaseAnimal{ 
	void eat() {
		System.out.println("This animal eats");
	}
}
class Bird implements Flyable {
	public void fly() {
		 System.out.println("The bird flies");
	 }
}

class Eagle extends BaseAnimal implements Flyable{
 public void fly() {
		System.out.println("The eagle flies");
	}
}
public class fourie {
	public static void main(String[] args) {
		Eagle a =new Eagle();
		a.eat();
		a.fly();
	}
	
	
}
