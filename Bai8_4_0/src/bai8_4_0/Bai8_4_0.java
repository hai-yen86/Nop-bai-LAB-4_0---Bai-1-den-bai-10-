/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package bai8_4_0;

import lab4.bai8.Department;
import lab4.bai8.Employee;

/**
 *
 * @author ACER
 */
public class Bai8_4_0 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
         // 1. Tạo nhân viên
        Employee emp = new Employee(101, "Nguyen Van A");

        // 2. Tạo phòng ban và gán nhân viên
        Department dept = new Department("IT", emp);

        // 3. In thông tin phòng ban
        dept.display();
    }
    
}
