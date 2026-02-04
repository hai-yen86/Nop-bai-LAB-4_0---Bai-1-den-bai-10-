/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package bai4_4_;

import lab4.bai4.Employee;

/**
 *
 * @author ACER
 */
public class Bai4_4_ {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // 1. Tạo nhân viên bằng constructor 1 tham số
        Employee e1 = new Employee("Nguyen Van A");

        // 2. Tạo nhân viên bằng constructor 3 tham số
        Employee e2 = new Employee(101, "Tran Thi B", -5000);

        // 3. Hiển thị danh sách nhân viên
        System.out.println("Danh sach nhan vien:");
        e1.display();
        e2.display();
    }
    
}
