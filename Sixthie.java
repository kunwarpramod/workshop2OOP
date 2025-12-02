package workshop2.superkeyword;
class Vehicle{
	void start() {
		System.out.println("Starts with power");
	}
}
class Car extends Vehicle{
	void start() {
		super.start();//calling the method of the parent class 
		System.out.println("Starts with ignition");
		
	}
}

public class Sixthie {
	public static void main(String[] args) {
		Car newcar = new Car();
		newcar.start();
		
	}
}
