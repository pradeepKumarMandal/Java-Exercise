abstract class Animal {
    // Abstract method
    abstract void sound();
    // Normal method
    void eat() {
        System.out.println("Animal is eating");
    }
}

class Dog extends Animal {
    void sound() {
        System.out.println("Dog barks");
    }
}

class Cat extends Animal {
    void sound() {
        System.out.println("Cat meows");
    }
}


public class File18_Abstractions {
    public static void main(String[] args) {

        Dog d = new Dog();
        d.sound();
        d.eat();

        Cat c = new Cat();
        c.sound();
        c.eat();
    }
}
