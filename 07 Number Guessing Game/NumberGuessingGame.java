import java.util.Scanner;
import java.util.Random;

public class NumberGuessingGame {
       public static void main(String[] args){
            Boolean check = true;
            Scanner scanner = new Scanner(System.in);
            do{
            Integer attempts = 5;
            Random rand = new Random();

            System.out.println("Choose Difficulty:");
            System.out.println();
            System.out.println("1. Easy");
            System.out.println("2. Medium");
            System.out.println("3. Hard");

            Integer choice = scanner.nextInt();

            if(choice==1){
                Integer randNumber = rand.nextInt(10)+1;
                while(attempts>=1){
                    System.out.println("Attemps remaining: " + attempts);
                    System.out.println("Guess the number:");
                    Integer answer = scanner.nextInt();
                    if(answer == randNumber){
                        System.out.println("Congratulations! You guessed correctly.");
                        break;
                    } else {
                        System.out.println("Oops! That was a wrong guess. Please try again.");
                        attempts = attempts - 1;
                    }
                }
                System.out.println("Game Over!");
                System.out.println("The correct number was " + randNumber);
                System.out.println("Do you want to try again? Enter Y or N.");
                scanner.nextLine();
                String tryAgain = scanner.nextLine();
                if(tryAgain.equalsIgnoreCase("Y")){
                    check = true;
                } else {
                    check = false;
                }
            } else if(choice==2){
                Integer randNumber = rand.nextInt(50)+1;
                while(attempts>=1){
                    System.out.println("Attemps remaining: " + attempts);
                    System.out.println("Guess the number:");
                    Integer answer = scanner.nextInt();
                    if(answer == randNumber){
                        System.out.println("Congratulations! You guessed correctly.");
                        break;
                    } else {
                        System.out.println("Oops! That was a wrong guess. Please try again.");
                        attempts = attempts - 1;
                    }
                }
                System.out.println("Game Over!");
                System.out.println("The correct number was " + randNumber);
                System.out.println("Do you want to try again? Enter Y or N.");
                scanner.nextLine();
                String tryAgain = scanner.nextLine();
                if(tryAgain.equalsIgnoreCase("Y")){
                    check = true;
                } else {
                    check = false;
                }
            } else if(choice==3){
                Integer randNumber = rand.nextInt(100)+1;
                while(attempts>=1){
                    System.out.println("Attemps remaining: " + attempts);
                    System.out.println("Guess the number:");
                    Integer answer = scanner.nextInt();
                    if(answer == randNumber){
                        System.out.println("Congratulations! You guessed correctly.");
                        break;
                    } else {
                        System.out.println("Oops! That was a wrong guess. Please try again.");
                        attempts = attempts - 1;
                    }
                }
                System.out.println("Game Over!");
                System.out.println("The correct number was " + randNumber);
                System.out.println("Do you want to try again? Enter Y or N.");
                scanner.nextLine();
                String tryAgain = scanner.nextLine();
                if(tryAgain.equalsIgnoreCase("Y")){
                    check = true;
                } else {
                    check = false;
                }
            } else {
                System.out.println("Invalid Choice, Please restart the game.");
            }
            } while (check);
            scanner.close();
            System.out.println("Thank you for playing the game, bye bye");
    }
}
