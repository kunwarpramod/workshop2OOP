package interfacejavaworkshop2;


	
	interface Swimable {
	    void swim();
	}

	
	interface Flyable {
	    void fly();
	}


	class Duck implements Swimable, Flyable {
	    @Override
	    public void swim() {
	        System.out.println("Duck is swimming.");
	    }

	    @Override
	    public void fly() {
	        System.out.println("Duck is flying.");
	    }
	}


	public class Tenth {
	    public static void main(String[] args) {
	        Duck d = new Duck();   
	        d.swim();              
	        d.fly();              
	    }
	

}
