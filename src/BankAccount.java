public class BankAccount {
    private double balance;

    public void deposit(double amount) {
        if(amount <= 0) {
            System.err.println("Amount must greater than zero");
            return;
        }
        balance = balance + amount;
        System.out.println("Deposit successful");
    }

    public void withdraw(double amount) {
        if(amount > balance) {
            System.err.println("Amount must be less than balance");
            return;
        }
        if(amount <= 0) {
            System.err.println("Amount must be greater than zero");
            return;
        }
        balance = balance - amount;
        System.out.println("Withdrawal successful");
    }
}
