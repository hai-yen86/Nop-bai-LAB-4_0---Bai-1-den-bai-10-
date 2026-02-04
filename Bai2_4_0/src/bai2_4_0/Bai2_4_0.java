/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package bai2_4_0;

import lab4.bai2.BankAccount;

/**
 *
 * @author ACER
 */
public class Bai2_4_0 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // 1. Tạo tài khoản ngân hàng
        BankAccount acc = new BankAccount("123456", "Nguyen Van A", 1000);

        // 2. In thông tin ban đầu
        acc.displayInfo();

        // 3. Nạp tiền
        acc.deposit(500);
        acc.displayInfo();

        // 4. Rút tiền
        acc.withdraw(300);
        acc.displayInfo();

        // 5. Rút quá số dư
        acc.withdraw(2000);
        acc.displayInfo();
    }
    
}
