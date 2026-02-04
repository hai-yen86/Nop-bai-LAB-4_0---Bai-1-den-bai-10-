package lab4.bai9;

public class Computer {

    // Thuộc tính
    private String model;
    private CPU cpu;   // kết tập (HAS-A)

    // Constructor đầy đủ
    public Computer(String model, CPU cpu) {
        this.model = model;
        this.cpu = cpu;
    }

    // Hiển thị thông tin máy tính
    public void displayInfo() {
        System.out.println("Computer Model: " + model);
        System.out.println("CPU Brand: " + cpu.getBrand());
        System.out.println("CPU Speed: " + cpu.getSpeed() + " GHz");
        System.out.println("------------------------");
    }
}
