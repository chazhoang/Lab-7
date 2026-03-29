import java.util.Scanner;

/**
 * Driver program that lets the user choose whole dollar or currency mode,
 * collects account information, processes monthly deposits, withdrawals,
 * and interest, and then displays the final totals.
 * @author Chaz Hoang
 * 3/29/26
 * @version 1.0
 */

public class BankAccountDemo
{
    public static void main (String[] args){
        Scanner keyboard = new Scanner(System.in);

        int choice;
        System.out.print("Press 1 to use whole dollars or 2 to use currency: ");
        choice = keyboard.nextInt();

        // input validation loop
        while (choice != 1 && choice != 2) {
            System.out.print("Press 1 to use whole dollars or 2 to use currency: ");
            choice = keyboard.nextInt();
        }

        if (choice == 1) {
            useWholeDollarMode();
        } else {
            useCurrencyMode();
        }
    }

    //used for menu option 1
    public static void useWholeDollarMode(){
        Scanner keyboard = new Scanner(System.in);
        System.out.print("What is your starting balance: $");
        int balance = keyboard.nextInt();
        System.out.print("What is your interest rate? (ie enter 3.5 for 3.5%): ");
        double intRate = keyboard.nextDouble();
        System.out.print("How many months do you want to calculate? ");
        int counter = keyboard.nextInt();
        System.out.println("===============================");

        BankAccount bankAccount = new BankAccount(balance, intRate);

        for(int i=1;i<=counter;i++){
            System.out.print("Enter Month " + i + " deposits $");
            bankAccount.makeDeposit(keyboard.nextInt());
            System.out.print("Enter Month " + i + " withdraws $");
            bankAccount.makeWithdraw(keyboard.nextInt());
            bankAccount.calcInterest();
        }

        System.out.printf("\nEnding balance: $%,.2f", bankAccount.getBalance());
        System.out.printf("\nTotal deposits: $%,.2f", bankAccount.getDeposit());
        System.out.printf("\nTotal withdraw: $%,.2f", bankAccount.getWithdraw());
        System.out.printf("\nTotal interest: $%,.2f", bankAccount.getInterest());
    }

    //used for menu option 2
    public static void useCurrencyMode(){
        Scanner keyboard = new Scanner(System.in);
        System.out.print("What is your starting balance: $");
        double balance = keyboard.nextDouble();
        System.out.print("What is your interest rate? (ie enter 3.5 for 3.5%): ");
        double intRate = keyboard.nextDouble();
        System.out.print("How many months do you want to calculate? ");
        int counter = keyboard.nextInt();
        System.out.println("===============================");

        BankAccount bankAccount = new BankAccount(balance, intRate);

        for(int i=1;i<=counter;i++){
            System.out.print("Enter Month " + i + " deposits $");
            bankAccount.makeDeposit(keyboard.nextDouble());
            System.out.print("Enter Month " + i + " withdraws $");
            bankAccount.makeWithdraw(keyboard.nextDouble());
            bankAccount.calcInterest();
        }

        System.out.printf("\nEnding balance: $%,.2f", bankAccount.getBalance());
        System.out.printf("\nTotal deposits: $%,.2f", bankAccount.getDeposit());
        System.out.printf("\nTotal withdraw: $%,.2f", bankAccount.getWithdraw());
        System.out.printf("\nTotal interest: $%,.2f", bankAccount.getInterest());
    }
}
