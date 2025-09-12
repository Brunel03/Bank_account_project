package Bank_system;

public class SavingAccount extends Account{
    private final double interestRate = 0.02;

    public SavingAccount(String accountNumber, String accountOwner, double balance) {
        super(accountNumber, accountOwner, balance);
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void checkBalance() {
        super.checkBalance();
    }

    public void deposit(double amount) {
        super.deposit(amount);
    }

    @Override
    public void monatsabschluss() {
        var balance = this.getBalance();
        balance += balance * (interestRate / 12);
        setBalance(balance);
    }

    @Override
    public String toString() {
        return String.format("Account Type: Saving Account\n") + super.toString();
    } 

}
