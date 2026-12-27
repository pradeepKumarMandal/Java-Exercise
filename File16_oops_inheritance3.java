class Parent {
    Parent() {
        System.out.println("Parent Constructor");
    }
    Parent(int x){
        System.out.println("I am parent class overload constructor with parameter having value : "+ x) ;
    }
}

class Child extends Parent {
    Child() {
        super(5);  // calls Parent constructor
        System.out.println("Child Constructor");
    }
}

class DerivedOfChild extends Child{
    DerivedOfChild(){
        System.out.println("I am constructor of Derived of child class") ;
    }
}

public class File16_oops_inheritance3 {
    public static void main(String[] args){
        Child obj = new Child() ;
        System.out.println("");
        DerivedOfChild obj2 = new DerivedOfChild() ;
    }
}
