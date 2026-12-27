import java.util.Scanner ;

public class File07_array2 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in) ;

        // char vowels[] = {'a' ,'e' ,'i' ,'o' , 'u'} ;  // this is valid
        char[] vowels = {'a' ,'e' ,'i' ,'o' , 'u'} ; // thsi is most prefered

        for(int i = 0 ; i < vowels.length ; i++){
            System.out.println(vowels[i]) ;
        }

        sc.close() ;

    }
}
