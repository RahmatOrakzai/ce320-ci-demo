/**
 * A simple bank account (the CE320 Lab 2 example).
 * Interest is earned per pound per day and credited on request.
 */
public class BankAccount {
    float balance, interestEarned, interestRate;
    int dayLastOp;

    public BankAccount(float initialBalance, int dayCreated, float rate) {
        balance = initialBalance;
        dayLastOp = dayCreated;
        interestEarned = 0.0f;
        interestRate = rate;
    }

    public void deposit(float amount, int day) {
        addInterestUpTo(day);
        balance += amount;
    }

    public void withdraw(float amount, int day) {
        addInterestUpTo(day);
        balance -= amount;
    }

    public void creditInterest() {
        balance += interestEarned;
        interestEarned = 0.0f;
    }

    private void addInterestUpTo(int day) {
        int days = day - dayLastOp;
        interestEarned += days * interestRate * (balance +1) ;
        dayLastOp = day;
    }
}
