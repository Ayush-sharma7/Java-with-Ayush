import java.util.*;

class Account {
    String accountNumber;
    String holderName;

    public Account(String accountNumber, String holderName) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
    }
}

class SavingAccount extends Account {
    double balance;

    public SavingAccount(String accountNumber, String holderName, double balance) {
        super(accountNumber, holderName);
        this.balance = balance;
    }

    public void showProfile() {
        System.out.print(accountNumber + " | " + holderName + " | " + "Balance: Rs.");
        System.out.printf("%.2f",balance);
    }
}

public class Accountdemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        HashMap<String, SavingAccount> Savings = new HashMap<>();

        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            String acno = sc.next();
            String name = sc.next();
            double balance = sc.nextDouble();

            SavingAccount sa1 = new SavingAccount(acno, name, balance);

            Savings.put(acno, sa1);
        }

        String acc = sc.next();

        if (Savings.containsKey(acc)) {
            Savings.get(acc).showProfile();
        } else {
            System.out.println("Account not found");
        }

        sc.close();
    }
}