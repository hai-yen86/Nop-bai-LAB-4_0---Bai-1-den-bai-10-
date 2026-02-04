/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package bai10_4_0;

import lab4.bai10.ClassRoom;
import lab4.bai10.Teacher;

/**
 *
 * @author ACER
 */
public class Bai10_4_0 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
         // Tạo giáo viên
        Teacher teacher = new Teacher("Nguyen Van A", "Java Programming");

        // Tạo lớp học
        ClassRoom classRoom = new ClassRoom("OOP Java", teacher);

        // In thông tin lớp học
        classRoom.display();
    }
    
}
