/* -------- Super Class -------- */
class Account {
    protected int accNo;
    protected String name;
    protected String accType;
    protected double balance;
    protected int day, month, year;

    static int autoAccNo = 1000;

    Account(String name, String accType, double balance, int d, int m, int y) {
        this.accNo = ++autoAccNo;
        this.name = name;
        this.accType = accType;
        this.balance = balance;
        this.day = d;
        this.month = m;
        this.year = y;

        System.out.println("Account Created Successfully");
        System.out.println("Account No: " + accNo +
                " | Name: " + name +
                " | Type: " + accType);
    }

    void checkBalance() {
        System.out.println("Current Balance: Rs " + balance);
    }

    void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited Rs " + amount);
    }


    void withdraw(double amount) {
        System.out.println("Withdrawal rules vary by account type");
    }
}

/* -------- Standard Account ----------- */
class StandardAccount extends Account {

    StandardAccount(String name, double balance, int d, int m, int y) {
        super(name, "Standard", balance, d, m, y);
    }


    void withdraw(double amount) {
        if (amount > balance) {
            System.out.println("Insufficient Balance");
        }
        else if (amount <= 100000) {
            balance -= amount;
            System.out.println("Withdrawn Rs " + amount + " (Free)");
        }
        else if (amount <= 500000) {
            double penalty = amount * 0.0005; // 0.05%
            balance -= (amount + penalty);
            System.out.println("Withdrawn Rs " + amount);
            System.out.println("Penalty Charged: Rs " + penalty);
        }
        else {
            System.out.println("Withdrawal limit exceeded for Standard Account");
        }
    }
}

/* -------- Premium Account -------- */
class PremiumAccount extends Account {

    PremiumAccount(String name, double balance, int d, int m, int y) {
        super(name, "Premium", balance, d, m, y);
    }

    @Override
    void withdraw(double amount) {
        if (amount > balance) {
            System.out.println("Insufficient Balance");
        }
        else if (amount <= 1000000) {
            balance -= amount;
            System.out.println("Withdrawn Rs " + amount + " (Premium Account)");
        }
        else {
            System.out.println("Daily withdrawal limit exceeded (Max Rs 10 Lakh)");
        }
    }
}

/* -------- Main Class (Driver) -------- */
public class BankDemo {
    public static void main(String[] args) {

        // Dynamic Method Dispatch
        Account acc1 = new StandardAccount("Rahul", 600000, 1, 1, 2025);
        Account acc2 = new PremiumAccount("Anita", 1500000, 2, 1, 2025);

        System.out.println("\n--- Standard Account Transactions ---");
        acc1.deposit(20000);
        acc1.withdraw(200000);
        acc1.checkBalance();

        System.out.println("\n--- Premium Account Transactions ---");
        acc2.deposit(50000);
        acc2.withdraw(800000);
        acc2.checkBalance();
    }
}
