import java.util.Scanner ;

class Animal {

    String name = "Animal";

    void eat() {
        System.out.println("Animal is eating");
    }
}

class Dog extends Animal {

    void bark() {
        System.out.println("Dog is barking");
    }
}


public class File16_oops_inheritance1{
    public static void main(String[] args){
        Dog d = new Dog();

        d.eat();   // inherited from Animal
        d.bark();  // Dog's own method
    }
}