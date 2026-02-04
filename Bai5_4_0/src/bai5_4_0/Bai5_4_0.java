/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package bai5_4_0;

import lab4.bai5.Calculator;

/**
 *
 * @author ACER
 */
public class Bai5_4_0 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Calculator cal = new Calculator();

        // Gọi add(int, int)
        int sum1 = cal.add(3, 5);
        System.out.println("Tong 2 so nguyen: " + sum1);

        // Gọi add(double, double)
        double sum2 = cal.add(2.5, 4.3);
        System.out.println("Tong 2 so thuc: " + sum2);

        // Gọi add(int, int, int)
        int sum3 = cal.add(1, 2, 3);
        System.out.println("Tong 3 so nguyen: " + sum3);
    }
    
}
