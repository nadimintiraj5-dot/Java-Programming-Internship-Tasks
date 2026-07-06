import java.util.Scanner;
public class NumberGuess {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int number = 1 + (int)(100 * Math.random());
        int k = 5;
        int i, guess;
        System.out.println("A number is randomly chosen between 1 and 100. Guess the number with in 5 attempts.");
        System.out.println("x:your have 5 attempts to guess the number,");
        for(i = 0; i <= 5; i++){
            System.out.println("guess the number");
            guess = sc.nextInt();
            if(guess == number){
                System.out.println("congratulations! you guessed the number.");
                break;
            }else if(guess < number && i != k-1){
                System.out.println("The number is greater than" + guess);
            }else if(guess > number && i != k-1){
                System.out.println("the number is less than" + guess);
            }

            } 
            }
            
            
            }
                
    
    
    

