/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package bai6_4_0;

import lab4.bai6.Rectangle;

/**
 *
 * @author ACER
 */
public class Bai6_4_0 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       // 1. Rectangle 1x1 (constructor không tham số)
        Rectangle r1 = new Rectangle();

        // 2. Hình vuông cạnh 4 (constructor 1 tham số)
        Rectangle r2 = new Rectangle(4);

        // 3. Hình chữ nhật 3x5 (constructor 2 tham số)
        Rectangle r3 = new Rectangle(3, 5);

        // In diện tích từng hình
        System.out.println("Dien tich r1 = " + r1.getArea());
        System.out.println("Dien tich r2 = " + r2.getArea());
        System.out.println("Dien tich r3 = " + r3.getArea());
    }
    
}
