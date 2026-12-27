// create a class Game which allows user to play "Guess the number" game once.
        // Game should have the following properties
        // 1. Constructors to generate the random number
        // 2. takeUserInput() to take a user input of number
        // 3. isCorrectNumber() to detect whether the number entered by the user is true
        // 4. getter and setter for noOfGuesses
        // Use properties such as noOfGuesses(int) , etc to get this task done !

import java.util.Scanner ;

class GuessNumberGame{
    private int number ;
    private int attempt ;

    public GuessNumberGame(){
        number = (int)(Math.random() * 100) + 1 ;
        attempt = 1 ;
    }
    public void takeInput( ){
        Scanner sc = new Scanner(System.in) ;
        System.out.print("Please Guess the Number : ") ;
        int n = sc.nextInt() ;
        if(number == n){
            System.out.println("Congratulations! You have Guessed the Correct number in "+ attempt +" attempt") ;
        }
        else if(number < n){
            System.out.println("Please Guess Smaller number") ;
            attempt++ ;
            takeInput() ;
        }
        else{
            System.out.println("Please Guess larger Number") ;
            attempt++ ;
            takeInput() ;
        }
    }
}

public class File15_oops_GuessNumberGame {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in) ;

        GuessNumberGame game1 = new GuessNumberGame();
        game1.takeInput();

        sc.close() ;
    }
}
