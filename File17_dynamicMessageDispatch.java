class Parent {
    void show() {
        System.out.println("Parent show()");
    }
}

class Child extends Parent {
    @Override
    void show() {
        System.out.println("Child show()");
    }
}

public class File17_dynamicMessageDispatch {
    public static void main(String[] args){
        Parent obj = new Child();

        obj.show();
    }
}
