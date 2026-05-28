import java.util.Random;
import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

class BankAccount {
    String name;
    long phoneNumber;
    String email;
    String accType;
    Integer AccountNumber;
    long balance;

    // Constructor
    BankAccount(String name, long phoneNumber, String email, String accType, Integer AccountNumber, long balance){
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.accType = accType;
        this.AccountNumber = AccountNumber;
        this.balance = balance;
    }

        void displayAccount(){
            System.out.println();
            System.out.println("Account Number: " + AccountNumber);
            System.out.println("Account Type: " + accType);
            System.out.println("Name: " + name);
            System.out.println("Phone Number: " + phoneNumber);
            System.out.println("Email: " + email);
            System.out.println();
        }
}

public class MiniBankingSystem {
    
    public static void main(String[] args){
        Random rand = new Random();
        
        Scanner scanner = new Scanner(System.in);
        Boolean checkStatus = true;
        List<BankAccount> bankAccounts = new ArrayList<>();
        
        
        while(checkStatus){
        System.out.println("Welcome to the Digital Banking System");
        System.out.println("Please choose what you want to do today:");
        System.out.println("1. Create Account");
        System.out.println("2. Deposit Money");
        System.out.println("3. Withdraw Money");
        System.out.println("4. Check Balance");
        System.out.println("5. View All Accounts");
        System.out.println("6. Exit");

        Integer choice = scanner.nextInt();

        // Input the user details for creating the account
        if(choice == 1){
            Integer AccountNumber = rand.nextInt(10000)+1;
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

            // input the user's choice into accountTypeChoice
            int accountTypeChoice = scanner.nextInt();
            String accType;

            // Assign the account type based on the user's choice

            if(accountTypeChoice == 1){
                accType = "Savings";
            } else{
                accType = "Current";
            }

            long balance = 0;

            BankAccount acc = new BankAccount(name, phoneNumber, email, accType, AccountNumber, balance);
            
            bankAccounts.add(acc);

            // call displayAccount Method
            acc.displayAccount();
        } else if (choice == 2){
            Boolean choice2Check = true;
                do{
                    System.out.println("Enter the account number to deposit the money");
                    scanner.nextLine();
                    Integer enteredAccountNumber = scanner.nextInt();

                    for (BankAccount account: bankAccounts){
                        // To-Do: Learn about primitive objects
                        if(account.AccountNumber.equals(enteredAccountNumber)){
                            System.out.println("Enter the amount to add in the denomination of 100's");
                            long amountToAdd = scanner.nextLong();
                            account.balance = account.balance + amountToAdd;
                            System.out.println("Successfully deposited your money");
                            System.out.println("Now your total balance is: "+ account.balance);
                            System.out.println();
                            choice2Check = false;
                        } else {
                            System.out.println("Account number not found, please try again!");
                            choice2Check = true;
                        }
                    }
                } while(choice2Check);  
            
        } else if (choice == 3){
            Boolean choice2Check = true;
                do{
                    System.out.println("Enter the account number to withdraw the money");
                    scanner.nextLine();
                    Integer enteredAccountNumber = scanner.nextInt();

                    for (BankAccount account: bankAccounts){
                        // To-Do: Learn about primitive objects
                        if(account.AccountNumber.equals(enteredAccountNumber)){
                            System.out.println("Enter the amount to withdraw");
                            long amountToWithdraw = scanner.nextLong();
                            if(amountToWithdraw > account.balance){
                                System.out.println("Insufficient balance");
                            } else {
                                account.balance -= amountToWithdraw;
                            }
                            System.out.println("The amount has been withdrawn");
                            System.out.println("Now your total balance is: "+ account.balance);
                            System.out.println();
                            choice2Check = false;
                        } else {
                            System.out.println("Account number not found, please try again!");
                            choice2Check = true;
                        }
                    }
                } while(choice2Check);  
        } else if (choice == 4){
            Boolean choice2Check = true;
                do{
                    System.out.println("Enter the account number to view the balance");
                    scanner.nextLine();
                    Integer enteredAccountNumber = scanner.nextInt();
                    for (BankAccount account: bankAccounts){
                        // To-Do: Learn about primitive objects
                        if(account.AccountNumber.equals(enteredAccountNumber)){
                            System.out.println("Your account total balance is: "+ account.balance);
                            System.out.println();
                            choice2Check = false;
                        } else {
                            System.out.println("Account number not found, please try again!");
                            choice2Check = true;
                        }
                    }
                } while(choice2Check);  
        } else if (choice == 5){
            for(BankAccount account: bankAccounts){
                account.displayAccount();
                System.out.println();
            }
        } else if(choice == 6){
            checkStatus = false;
        } else {
            System.out.println("Invalid Input Try again.");
        }
        };

        scanner.close();

    }

}

