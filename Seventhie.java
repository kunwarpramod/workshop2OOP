package workshop2.abstractclassesandmethods;

abstract class Shape{
	abstract double area(); 
	
}
class Circle extends Shape {
	double radius;
	Circle(double radius){
		this.radius = radius ;
		
	}
	double area() {
		 return Math.PI * radius * radius;
	}
	
}
class Rectangle extends Shape{
	double length, breadth;
	Rectangle(double length, double breadth){
		this.length = length;
		this.breadth = breadth;
	}
	double area() {
		return length*breadth;
	}
}
public class Seventhie {
		public static void main(String[] args) {
			Shape a1 = new  Circle(4);
			Shape a2 = new Rectangle(4,5);
			System.out.println("The area of a cirle is :"+ a1.area());
			System.out.println("The area of a rectangle is: " + a2.area());
			
			
		}
}
