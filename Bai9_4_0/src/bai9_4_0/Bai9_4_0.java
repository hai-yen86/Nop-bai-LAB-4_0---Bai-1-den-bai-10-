/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package bai9_4_0;

import lab4.bai9.CPU;
import lab4.bai9.Computer;

/**
 *
 * @author ACER
 */
public class Bai9_4_0 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
         // Tạo CPU
        CPU cpu = new CPU("Intel Core i5", 3.2);

        // Tạo Computer
        Computer computer = new Computer("Dell Inspiron", cpu);

        // Hiển thị thông tin máy tính
        computer.displayInfo();
    }
    
}
