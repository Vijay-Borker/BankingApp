class CurrentAccount extends BankAccount {
    private static final double OVERDRAFT_LIMIT = -1000;

    public CurrentAccount(String accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    public void deposit(double amount) {
        setBalance(getBalance() + amount);
        System.out.println("Deposited " + amount + " into Current Account");
    }

    @Override
    public void withDraw(double amount) {
        if (getBalance() - amount >= OVERDRAFT_LIMIT) {
            setBalance(getBalance() - amount);
            System.out.println("Withdrawn " + amount + "from Current Account");
        } else {
            System.out.println("Withdrawal failed! Overdraft limit exceeded");
        }
    }

    @Override
    public void withdraw(double amount) {

    }
}
