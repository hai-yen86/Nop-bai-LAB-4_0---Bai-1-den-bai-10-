package example4;

public class Diem {
    private int x, y;

    // Constructor không tham số
    public Diem() {
    }

    // Constructor có tham số
    public Diem(int x, int y) {
        this.x = x;
        this.y = y;
    }

    // setter cho x
    public void setX(int x) {
        this.x = x;
    }

    // getter cho x
    public int getX() {
        return x;
    }

    // hiển thị điểm
    public void hienThiDiem() {
        System.out.print("(" + x + ", " + y + ")");
    }
}
