package interfacejavaworkshop2;


interface A {
 default void show() {
     System.out.println("Interface A's show()");
 }
}


interface B {
 default void show() {
     System.out.println("Interface B's show()");
 }
}


class C implements A, B {
 @Override
 public void show() {
  
     A.super.show(); 
     B.super.show(); 
     System.out.println("Class C's resolved show()");
 }
}


public class Twelventh {
 public static void main(String[] args) {
     C obj = new C();
     obj.show();
 }
}
