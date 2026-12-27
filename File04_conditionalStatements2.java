import java.util.Scanner ;

public class File04_conditionalStatements2 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in) ;

        System.out.print("Enter First Number : ") ;
        int num1 = sc.nextInt() ;

        System.out.print("Enter Second Number : ");
        int num2 = sc.nextInt() ;

        System.out.print("Enter Operator(+ , - , * , / ) : ") ;
        char operator = sc.next().charAt(0) ;

        double result ;

        switch(operator){
            case '+' :
                result = num1 + num2 ;
                System.out.println("The sum of number is : " + result) ;
                break ;
            case '-' :
                result = num1 - num2 ;
                if( result < 0) 
                    result = (-1)*result ;
                System.out.println("The difference between number is : "+ result) ;
                break ;
            case '*' :
                result = num1 * num2 ;
                System.out.println("The Product of number is : " + result) ;
                break ;
            case '/' :
                result = (double)num1 / num2 ;
                System.out.println("Division : " + result) ;
            default :
                System.out.println("Invalid operator.");
        }

        sc.close() ;

    }
}
