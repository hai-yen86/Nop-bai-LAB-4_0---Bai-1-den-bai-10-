package example4;

public class TuGiac {
    private Diem A, B, C, D;

    // Constructor
    public TuGiac(Diem A, Diem B, Diem C, Diem D) {
        this.A = A;
        this.B = B;
        this.C = C;
        this.D = D;
    }

    // hiển thị tứ giác
    public void hienThiTuGiac() {
        System.out.print("Tu giac co 4 diem: ");
        A.hienThiDiem();
        System.out.print(" ");
        B.hienThiDiem();
        System.out.print(" ");
        C.hienThiDiem();
        System.out.print(" ");
        D.hienThiDiem();
    }
}
