/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package example4;

/**
 *
 * @author ACER
 */
public class Example4 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Diem d1 = new Diem(0, 0);
        Diem d2 = new Diem(4, 0);
        Diem d3 = new Diem(4, 3);
        Diem d4 = new Diem(0, 3);

        TuGiac tg = new TuGiac(d1, d2, d3, d4);

        tg.hienThiTuGiac();
    }
    
}
