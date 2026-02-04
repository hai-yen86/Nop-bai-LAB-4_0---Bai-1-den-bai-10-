/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package bai7_4_0;

import lab4.bai7.Address;
import lab4.bai7.Student;

/**
 *
 * @author ACER
 */
public class Bai7_4_0 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // 1. Tạo Address
        Address addr = new Address("123 Nguyen Trai", "Ha Noi");

        // 2. Gán Address cho Student
        Student st = new Student("SV01", "Nguyen Van A", addr);

        // 3. Hiển thị thông tin sinh viên
        st.display();
    }
    
}
