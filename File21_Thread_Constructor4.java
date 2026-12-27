class MyTask implements Runnable {

    public void run() {
        System.out.println("Task is executing");

        System.out.println(
            "Thread Name: " +
            Thread.currentThread().getName()
        );
    }
}

public class File21_Thread_Constructor4 {
     public static void main(String[] args) {

        MyTask obj = new MyTask();

        Thread t1 = new Thread(obj, "MyFirstThread");

        t1.start();
    }
}
