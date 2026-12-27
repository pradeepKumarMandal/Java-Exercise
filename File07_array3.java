import java.util.Scanner ;

public class File07_array3 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in) ;

        // String name[] = {"Rohit" , "Mohit" , "Ajay" , "Vijay" , "Rahul"};  // this is valid
        String[] name= {"Rohit" , "Mohit" , "Ajay" , "Vijay" , "Rahul"};  // this is most prefered

        for(int i = 0 ; i < name.length ; i++){
            System.out.println(name[i]) ;
        }

        sc.close() ;

    }
}
