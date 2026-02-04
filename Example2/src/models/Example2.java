/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package models;

/**
 *
 * @author ACER
 */
public class Example2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        BankAccount acc1 = new BankAccount();

        // dùng setter
        acc1.setOwner("Hai Yen");
        acc1.setBalance(5000);

        // dùng getter
        System.out.println("Owner: " + acc1.getOwner());
        System.out.println("Balance: " + acc1.getBalance());
    }
}
