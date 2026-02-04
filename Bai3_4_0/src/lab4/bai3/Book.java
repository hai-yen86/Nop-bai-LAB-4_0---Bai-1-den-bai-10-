package lab4.bai3;

public class Book {
    // 1. Thuộc tính
    private int id;
    private String title;
    private double price;

    // 2. Constructor không tham số
    public Book() {
        this.price = 0;   // giá mặc định
    }

    // 3. Constructor có đầy đủ tham số
    public Book(int id, String title, double price) {
        this.id = id;
        this.title = title;
        this.price = price;
    }

    // 4. Hiển thị thông tin sách
    public void display() {
        System.out.println("ID: " + id);
        System.out.println("Title: " + title);
        System.out.println("Price: " + price);
        System.out.println("----------------------");
    }
}
