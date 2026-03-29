
/**
 * BankAccount class stores a savings account balance, total withdrawals, total deposits,
 * , total interest earned, and the monthly interest rate.
 * It also provides methods to deposit, withdraw, and calculate monthly interest.
 *
 * @author Chaz Hoang
 * 3/29/26
 * @version v1.0
 */

public class BankAccount {

    private double balance;       // updated monthly
    private double deposit;       // total deposits
    private double withdraw;      // total withdrawals
    private double interest;      // total interest earned
    private double monthlyIntRate; // monthly interest rate (APR/12)

    /**
     * No-arg constructor.
     * Sets monthly interest rate to 4.4% / 12.
     * All other fields default to 0.
     */
    public BankAccount() {
        this.monthlyIntRate = 0.044 / 12;
        this.balance = 0;
        this.deposit = 0;
        this.withdraw = 0;
        this.interest = 0;
    }

    /**
     * Constructor using int balance and double interest rate.
     * Converts APR to monthly rate by dividing by 100, then by 12.
     *
     * @param inBalance starting balance as an int
     * @param intRate annual interest rate (APR) as a percent (e.g., 4.4)
     */
    public BankAccount(int inBalance, double intRate) {
        this.balance = inBalance;
        this.monthlyIntRate = (intRate / 100) / 12;
        this.deposit = 0;
        this.withdraw = 0;
        this.interest = 0;
    }

    /**
     * Constructor using double balance and double interest rate.
     * Converts APR to monthly rate by dividing by 100, then by 12.
     *
     * @param inBalance starting balance as a double
     * @param intRate annual interest rate (APR) as a percent (e.g., 4.4)
     */
    public BankAccount(double inBalance, double intRate) {
        this.balance = inBalance;
        this.monthlyIntRate = (intRate / 100) / 12;
        this.deposit = 0;
        this.withdraw = 0;
        this.interest = 0;
    }

    /**
     * Adds a deposit to the account.
     *
     * @param add deposit amount as a double
     */
    public void makeDeposit(double add) {
        balance += add;
        deposit += add;
    }

    /**
     * Adds a deposit to the account.
     *
     * @param add deposit amount as an int
     */
    public void makeDeposit(int add) {
        balance += add;
        deposit += add;
    }

    /**
     * Subtracts a withdrawal from the account.
     *
     * @param sub withdrawal amount as a double
     */
    public void makeWithdraw(double sub) {
        balance -= sub;
        withdraw += sub;
    }

    /**
     * Subtracts a withdrawal from the account.
     *
     * @param sub withdrawal amount as an int
     */
    public void makeWithdraw(int sub) {
        balance -= sub;
        withdraw += sub;
    }

    /**
     * Calculates monthly interest and adds it to the balance.
     * Interest is only added if the balance is greater than 0.
     */
    public void calcInterest() {
        if (balance > 0) {
            double monthlyInterest = balance * monthlyIntRate;
            balance += monthlyInterest;
            interest += monthlyInterest;
        }
    }

    /**
     * @return current balance
     */
    public double getBalance() {
        return balance;
    }

    /**
     * @return total deposits
     */
    public double getDeposit() {
        return deposit;
    }

    /**
     * @return total withdrawals
     */
    public double getWithdraw() {
        return withdraw;
    }

    /**
     * @return total interest earned
     */
    public double getInterest() {
        return interest;
    }
}
