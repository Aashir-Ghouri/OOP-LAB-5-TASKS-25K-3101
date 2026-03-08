class Account {
    int accountNumber;
    double balance;

    static int totalAccounts = 0;
    static double totalBankBalance = 0;

    public Account(int Paccnum, double Pbal) {
        this.accountNumber = Paccnum;
        this.balance = Pbal;

        totalAccounts++;
        totalBankBalance += balance;
    }

    public static void displayBankSummary() {
        System.out.println("Total Accounts across all branches: " + totalAccounts);
        System.out.println("Total Bank Assets: " + totalBankBalance);
    }
}

public class BankSystem {
    public static void main(String[] args) {
        Account branchA1 = new Account(101, 5000.0);
        Account branchA2 = new Account(102, 2500.0);
        Account branchB1 = new Account(201, 10000.0);
        Account branchB2 = new Account(202, 500.0);
        Account branchC1 = new Account(301, 1200.0);
        
        Account.displayBankSummary();
    }
}