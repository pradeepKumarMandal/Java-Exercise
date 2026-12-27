import java.util.Scanner ;

public class File03_inputs {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in) ;
        System.out.print("Enter Your Name : ") ;
        String name = sc.nextLine() ;

        System.out.print("Enter Your age : ");
        int age = sc.nextInt() ;

        System.out.print("Enter Your CGPA : ") ;
        float cgpa = sc.nextFloat() ;


        System.out.println("Name : " + name) ;
        System.out.println("Age : " + age) ;
        System.out.println("CGPA : "+ cgpa) ;

        sc.close() ;
     }
}


//nextInt()
//nextFloat()
