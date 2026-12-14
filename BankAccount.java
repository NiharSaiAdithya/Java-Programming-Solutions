class BankAccount {
    private final String accountHolder;
    private double balance;

    public BankAccount(String accountHolder, double openingBalance) {
        this.accountHolder = accountHolder;
        this.balance = Math.max(0, openingBalance);
    }

    public void deposit(double amount) {
        if (amount > 0) balance += amount;
    }

    public boolean withdraw(double amount) {
        if (amount <= 0 || amount > balance) return false;
        balance -= amount;
        return true;
    }

    public void display() {
        System.out.println(accountHolder + " - Balance: " + balance);
    }

    public static void main(String[] args) {
        BankAccount account = new BankAccount("Sample User", 1000);
        account.deposit(250);
        account.withdraw(300);
        account.display();
    }
}
