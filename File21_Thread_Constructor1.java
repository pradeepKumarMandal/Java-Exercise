class MyThread extends Thread {

    public void run() {
        System.out.println("Thread is running");
    }
}

public class File21_Thread_Constructor1 {

    public static void main(String[] args) {

        MyThread t1 = new MyThread();

        t1.start();

        System.out.println("Thread name: " + t1.getName());
    }

}
