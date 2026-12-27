import java.util.Scanner ;

public class File10_BitwiseManipulation1 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in) ;

        int n = 14 ;  // 1110
        System.out.println("Number : "+ n) ;

        //Get Bit 
        for(int pos = 0 ; pos < 4 ; pos++){
            int bit = (n & (1<<pos) ) != 0 ? 1 : 0  ;
            System.out.println("Bit "+ pos + " : " + bit) ;
        }

        // set Bit
        System.out.println("Set Bit") ;
        int m = 10 ; // 1010
        int pos = 2 ;
        int newNumber = (1 << pos) | m ;   // 1110  : 14
        System.out.println(newNumber) ;

        // Clear Bit
        System.out.println("\nClear Bit");
        m = 10 ; // 1010
        pos = 1 ;
        newNumber = ~(1 << pos) & m ;   // 1000 : 8
        System.out.println(newNumber) ;


        sc.close() ;
    }
}
