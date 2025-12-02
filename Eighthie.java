package workshop2.abstractclassesandmethods;
abstract class Appliance{
	void turnon() {
		System.out.println("This machine turns on");
	}
   abstract void operate();
   void power() {
	   System.out.println("this gives the power");
   }

	
}
class WashingMachine extends Appliance{
	void operate(){
		System.out.println("This machine operates");
	}
}

public class Eighthie {
	public static void main(String[] args) {
		WashingMachine t = new WashingMachine();
		t.turnon();
		t.operate();
		t.power();
		
	}
}
