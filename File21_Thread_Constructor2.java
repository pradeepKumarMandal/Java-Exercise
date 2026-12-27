class MyThread extends Thread {

    MyThread(String name) {
        super(name);
    }

    public void run() {
        System.out.println("Thread is running");
        System.out.println("Name: " + getName());
    }
}

public class File21_Thread_Constructor2 {
     public static void main(String[] args) {

        MyThread t1 = new MyThread("FirstThread");

        t1.start();
    }
}
