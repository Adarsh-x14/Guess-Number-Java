import java.util.*;
public class GuessNumberGame{
    public static void main(String []args){

    Scanner sc = new Scanner(System.in);
    Random r = new Random();
        int number = r.nextInt(100)+1;
        int guess = 0;
        int attempts = 0;
        System.out.println("enter your guess number into 1 to 100");

        while (guess != number) {
            System.out.print("Enter your guess: \n");
            guess = sc.nextInt();
            
            if(guess <=100){
                attempts++;

            if (guess > number) {
                System.out.println("Too High!------------------------- Try again.\n");
            } 
            else if (guess < number) {
                System.out.println("Too Low! Try again.\n");
            } 
            else {
                System.out.println(number+ " = is Correct! You guessed in " + attempts + " attempts.");
            }
        }else{
            System.out.println("\nInvalid\nchoose onle 1 to 100\n ");
        }
            

    }
}
}