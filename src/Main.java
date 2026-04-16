public class Main {
    public static void main(String[] args) {
        BankAccount icici_account = new BankAccount();
        icici_account.deposit(5000);
        icici_account.withdraw(2000);
        
        icici_account.deposit(-10);
        icici_account.withdraw(0);
        icici_account.withdraw(3500);
    }
}