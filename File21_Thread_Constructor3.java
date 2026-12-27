class MyTask implements Runnable {

    public void run() {
        System.out.println("Task is executing");
    }
}

public class File21_Thread_Constructor3 {
    public static void main(String[] args) {

        MyTask obj = new MyTask();

        Thread t1 = new Thread(obj);

        t1.start();
    }
}
