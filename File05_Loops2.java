import java.util.Scanner ;

public class File05_Loops2 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in) ;

        // while loop
        int i = 1 ; 
        while(i <= 10){
            System.out.println("hello World "+ i) ;
            i++ ;
        }

        sc.close() ;
    }
}
