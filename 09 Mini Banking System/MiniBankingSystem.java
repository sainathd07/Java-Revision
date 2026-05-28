import java.util.Random;
import java.util.Scanner;

public class MiniBankingSystem {
    
    public static void createAccount(String name, long phoneNumber, String email, String accType, Integer AccountNumber){
        System.out.println("Account created successfully");
        System.out.println("Here are the account details:");
        System.out.println("Account Number: " + AccountNumber);
        System.out.println("Account Type: " + accType);
        System.out.println("Name: " + name);
        System.out.println("Phone Number: " + phoneNumber);
        System.out.println("Email: " + email);
    }
    public static void main(String[] args){
        Random rand = new Random();
        Integer AccountNumber = rand.nextInt(10000)+1;
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to the Digital Banking System");
        System.out.println("Please choose what you want to do today:");
        System.out.println("1. Create Account");
        System.out.println("2. Deposit Money");
        System.out.println("3. Withdraw Money");
        System.out.println("4. Check Balance");
        System.out.println("5. View All Accounts");

        Integer choice = scanner.nextInt();

        if(choice == 1){
            System.out.println("Let's create your account today!");
            System.out.println("Please enter the following details");
            System.out.println("Your Name:");
            
            scanner.nextLine();
            String name = scanner.nextLine();
            System.out.println("Your Phone Number");
            long phoneNumber = scanner.nextLong();
            scanner.nextLine();
            System.out.println("Your Email:");
            String email = scanner.nextLine();
            System.out.println("Please select the type of account you wish to open.");
            System.out.println("1. Savings Account");
            System.out.println("2. Current Account");

            int accountTypeChoice = scanner.nextInt();
            String accType;

            if(accountTypeChoice == 1){
                accType = "Savings";
            } else{
                accType = "Current";
            }

            createAccount(name, phoneNumber, email, accType, AccountNumber);
            

        }
        scanner.close();

    }
}
