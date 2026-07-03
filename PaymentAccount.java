
public class PaymentAccount {
    private double balance;

    public PaymentAccount(double balance) {
        this.balance = balance;
    }

    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount > balance) {
            throw new InsufficientFundsException(
                "Insufficient funds: Cannot withdraw UGX " + amount + ": available balance is UGX " + balance);
        }
        balance -= amount;
    }
}
