/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package bai1_4_0;

import lab4.bai1.Student;

/**
 *
 * @author ACER
 */
public class Bai1_4_0 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
          // 1. Khởi tạo đối tượng Student
        Student st = new Student();

        // 2. Gán dữ liệu qua setter
        st.setId("SV01");
        st.setName("Nguyen Van A");
        st.setScore(6.5);

        // 3. Hiển thị thông tin
        st.display();

        // 4. Gọi isPass riêng (nếu thầy yêu cầu)
        if (st.isPass()) {
            System.out.println("=> Sinh vien DAT");
        } else {
            System.out.println("=> Sinh vien KHONG DAT");
        }
    }
    
}
