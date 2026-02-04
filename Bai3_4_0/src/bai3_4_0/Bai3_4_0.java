/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package bai3_4_0;

import lab4.bai3.Book;

/**
 *
 * @author ACER
 */
public class Bai3_4_0 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
         // 1. Tạo sách bằng constructor không tham số
        Book b1 = new Book();
        b1.display();

        // 2. Tạo sách bằng constructor có tham số
        Book b2 = new Book(101, "Lap trinh Java", 120000);
        b2.display();
    }
    
}
