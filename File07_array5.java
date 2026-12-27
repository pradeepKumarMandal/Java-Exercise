import java.util.Scanner ;

public class File07_array5 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in) ;

        //int[][] arr = new int[3][3]  // this is method 1 to declare

        int[][] arr ;
        arr = new int[][] {
            {10, 20, 30},
            {40, 50, 60},
            {70, 80, 90}
        };

        for(int i = 0 ; i < 3 ; i++){
            for(int j = 0 ; j < 3 ; j++){
                System.out.print(arr[i][j]) ;
                System.out.print(" ") ;
            }
            System.out.print("\n") ;
        }

        sc.close();
    }
}
