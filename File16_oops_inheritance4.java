// Method Overriding using Inheritance in Java

class Parent {
    void show() {
        System.out.println("This is Parent class");
    }
}

class Child extends Parent {
    void show() {
        System.out.println("This is Child class");
    }
}

public class File16_oops_inheritance4 {
   public static void main(String[] args){
    Child obj = new Child() ;
    obj.show();

   } 
}
