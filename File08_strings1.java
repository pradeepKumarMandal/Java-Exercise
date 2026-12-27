public class File08_strings1 {
    public static void main(String[] args){

        String firstName = "Tony";
        String secondName = "Stark" ;
        String fullName = firstName + " "+ secondName ;
        System.out.println(fullName) ;
        System.out.println("Length of fullName is : " + fullName.length()) ;

        for(int i = 0 ; i < fullName.length() ; i++){
            System.out.println(fullName.charAt(i)) ;
        }
    }
}
