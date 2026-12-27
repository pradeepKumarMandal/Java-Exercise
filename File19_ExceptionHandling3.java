public class File19_ExceptionHandling3 {
    public static void main(String[] args) {

        try {
            int a = 10;
            int b = 10;

            // ArithmeticException
            System.out.println(a / b);

            int arr[] = {10, 20, 30};

            // ArrayIndexOutOfBoundsException
            System.out.println(arr[2]);

            // NumberFormatException
            int num = Integer.parseInt("Hello");

        }

        catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero");
        }

        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Invalid array index");
        }

        catch (NumberFormatException e) {
            System.out.println("Invalid number format");
        }

        catch (Exception e) {
            System.out.println("Some other exception occurred");
        }

        System.out.println("Program continues...");
    }
}
