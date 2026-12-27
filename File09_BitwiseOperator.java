import java.util.Scanner ;

public class File09_BitwiseOperator {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in) ;
        int a = 5;
        int b = 3;

        System.out.println("a : "+ a) ;
        System.out.println("b : "+ b) ;

        System.out.println("AND : " + (a & b));
        System.out.println("OR  : " + (a | b));
        System.out.println("XOR : " + (a ^ b));
        System.out.println("NOT : " + (~a));

        System.out.println("Left Shift a (by 1) : " + (a << 1));
        System.out.println("Right Shift a (by 1) : " + (a >> 1));

        sc.close() ;

    }
}
