class NumberThread extends Thread {
    public void run() {

        for(int i = 1; i <= 5; i++) {
            System.out.println("Number: " + i);
        }
    }
}

class AlphabetThread extends Thread {
    public void run() {

        for(char ch = 'A'; ch <= 'E'; ch++) {
            System.out.println("Alphabet: " + ch);
        }
    }
}


public class File21_Thread_Method2 {
    public static void main(String[] args) {

        NumberThread t1 = new NumberThread();
        AlphabetThread t2 = new AlphabetThread();

        
        t1.start();
        try{
            t1.join();
        }
        catch(InterruptedException e) {
            System.out.println(e);
        }

        t2.start();
    }
}
