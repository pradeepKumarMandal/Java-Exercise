import java.util.Scanner ;

public class File06_Functions1 {
    public static void printName(String name){
        System.out.println(name) ;
    }
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in) ;
        System.out.print("Enter name :" );
        String name = sc.nextLine();

        printName(name);
        sc.close() ;
    }
}
