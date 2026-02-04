package lab4.bai6;

public class Rectangle {

    // 1. Thuộc tính
    private double width;
    private double height;

    // 2. Constructor không tham số → hình chữ nhật 1x1
    public Rectangle() {
        this.width = 1;
        this.height = 1;
    }

    // 3. Constructor 1 tham số → hình vuông
    public Rectangle(double side) {
        this.width = side;
        this.height = side;
    }

    // 4. Constructor 2 tham số → hình chữ nhật bất kỳ
    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    // 5. Tính diện tích
    public double getArea() {
        return width * height;
    }
}
