package Bank_system;

public class SavingAccount extends Account{
    private final double interestRate = 0.02;

    public SavingAccount(String accountNumber, String accountOwner, String dateOfCreation, double balance) {
        super(accountNumber, accountOwner, dateOfCreation, balance);
    }

    public double getInterestRate() {
        return interestRate;
    }

    @Override
    public void monthlyClosing(){
        var balance = this.getBalance();
        balance += balance * (interestRate / 12);
        setBalance(balance);
    }

    @Override
    public String toString() {
        return String.format("Account Type: Saving Account\n") 
                + super.toString() + 
                String.format("Interest Rate: %.2f %%\n", getInterestRate() * 100);
    } 

}
