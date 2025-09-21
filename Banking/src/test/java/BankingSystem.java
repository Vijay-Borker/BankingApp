
    public class BankingSystem {

    //Test

        public static void main(String[] args) {

            BankAccount savings = new SavingsAccount("SA123", 1000);
            BankAccount current = new CurrentAccount("CA456", 2000);

            // Encapsulation accessing through methods
            System.out.println("Savings Account Balance: " + savings.getBalance());
            System.out.println("Current Account Balance: " + current.getBalance());

            savings.deposit(500);
            savings.withDraw(800);
            savings.withDraw(900);

            current.deposit(1000);
            current.withDraw(2500);
            current.withDraw(2000);

            System.out.println("Final Savings Balance: " + savings.getBalance());
            System.out.println("Final Current Balance " + current.getBalance());
        }
    }

