import java.util.Scanner ;

public class File05_Loops1 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in) ;

        // for loop
        for(int i = 1 ; i <= 100 ; i++){
            System.out.println("Hello World " + i) ;
        }

        sc.close() ;
    }
}
