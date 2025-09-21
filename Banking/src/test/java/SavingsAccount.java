//Abstraction: methods to be implemented by child class
class SavingsAccount extends BankAccount {
    private static final double MIN_BALANCE = 500;

    public SavingsAccount(String accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    public void deposit(double amount) {
        setBalance(getBalance() + amount);
        System.out.println("Deposited " + amount + " into Savings Account.");
    }

    @Override
    public void withDraw(double amount) {

    }

    @Override
    public void withdraw(double amount) {
        if (getBalance() - amount >= MIN_BALANCE) {
            setBalance(getBalance() - amount);
            System.out.println("WithDrawn " + amount + " from Savings Account.");
        } else {
            System.out.println("Withdrawal Failed! Minimum balance requirement not met");
        }
    }
}