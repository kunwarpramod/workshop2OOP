package interfacejavaworkshop2;
interface Runnable {
	 void run();
	
}
class Car implements Runnable
{
	@Override
	public void run() {
		System.out.println("The car runs faster than bike ohoooo");
	}
}
public class Ninenth {
		public static void main(String[] args) {
			Car tesla = new Car();
			tesla.run();
		}
}
