package lab4.bai2;

public class BankAccount {
    // 1. Thuộc tính private
    private String accountNumber;
    private String ownerName;
    private double balance;

    // 2. Constructor
    public BankAccount(String accountNumber, String ownerName, double balance) {
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        this.balance = balance;
    }

    // 3. Nạp tiền
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Nap tien thanh cong: +" + amount);
        } else {
            System.out.println("So tien nap phai > 0");
        }
    }

    // 4. Rút tiền
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Rut tien thanh cong: -" + amount);
        } else {
            System.out.println("Rut tien that bai! So du khong du.");
        }
    }

    // 5. Hiển thị thông tin
    public void displayInfo() {
        System.out.println("So tai khoan: " + accountNumber);
        System.out.println("Chu tai khoan: " + ownerName);
        System.out.println("So du hien tai: " + balance);
        System.out.println("--------------------------");
    }
}
