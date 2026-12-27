public class File19_ExceptionHandling5 {

    public static void main(String[] args) {

        try {
            int a = 10 / 0;

            System.out.println(a);
        }

        finally {
            System.out.println("Finally block executed");
        }

        System.out.println("Program ended");
    }
}
