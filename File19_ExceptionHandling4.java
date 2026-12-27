public class File19_ExceptionHandling4 {
    public static void main(String[] args) {

        try {
            System.out.println("Outer try block started");

            // Inner try-catch
            try {
                int a = 10;
                int b = 0;

                // ArithmeticException
                System.out.println(a / b);
            }

            catch (ArithmeticException e) {
                System.out.println("Inner catch: Cannot divide by zero");
            }

            System.out.println("Outer try block continues");

            int arr[] = {10, 20, 30};

            // ArrayIndexOutOfBoundsException
            System.out.println(arr[5]);
        }

        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Outer catch: Invalid array index");
        }

        System.out.println("Program continues...");
    }
}
