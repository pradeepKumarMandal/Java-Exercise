import java.util.Scanner ;

public class File07_array1 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in) ;

        //int arr[] = {5 , 4 , 3 , 2 ,1} ; // this is valid
        int arr[] = {5 , 4 , 3 , 2 ,1} ; // this is most prefered
        for(int i = 0 ; i < arr.length ; i++){
            System.out.println(arr[i]) ;
        }

        sc.close() ;
    }
}
