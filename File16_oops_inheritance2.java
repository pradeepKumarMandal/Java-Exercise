// Constructors in inheritance
class Parent {
    Parent() {
        System.out.println("Parent constructor");
    }
}

class Child extends Parent {
    Child() {
        System.out.println("Child constructor");
    }
}

public class File16_oops_inheritance2 {
    public static void main(String[] args){
        Child obj = new Child() ;
    }
}
