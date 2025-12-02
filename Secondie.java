package workshop2;
//multilevel inheritance
class Person{
	void displayInfo() {
		System.out.println("This is first class");
	}
	
}
class Employee extends Person{
	void displayRole(){
		System.out.println("This is second  class ");
	}
}
class Manager extends Employee{
	void displayDepartment() {
		System.out.println("This is third class");
	}
}
public class Secondie {
	public static void main(String[] args) {
		Manager ram = new Manager();
		ram.displayDepartment();
		ram.displayRole();
		ram.displayInfo();
	}
}
