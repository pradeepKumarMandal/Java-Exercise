import java.util.Scanner ;

public class File08_stringsBuilder1 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in) ;

        StringBuilder sb = new StringBuilder("Tony") ;
        System.out.println(sb) ;

        System.out.println(sb.charAt(0)) ;

        sb.setCharAt(0 , 'P') ;
        System.out.println(sb) ;

        sb.insert(0 , 'S');
        System.out.println(sb);

        sb.insert(3 , 'n');
        System.out.println(sb);

        //delete the extra 'n'
        sb.delete(3,4); // second number is non- inclusive
        System.out.println(sb);

        //append
        sb.append("Hello") ;
        System.out.println(sb) ;

        // legth of string Builder
        System.out.println(sb.length()) ;

        sc.close() ;
    }
}
