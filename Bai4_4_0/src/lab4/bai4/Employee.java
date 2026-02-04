package lab4.bai4;

public class Employee {

    // 1. Thuộc tính
    private int id;
    private String name;
    private double salary;

    // 2. Constructor 1 tham số (name)
    public Employee(String name) {
        this.name = name;
        this.salary = 0;   // lương mặc định
    }

    // 3. Constructor 3 tham số (id, name, salary)
    public Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;

        // kiểm tra salary < 0
        if (salary < 0) {
            this.salary = 0;
        } else {
            this.salary = salary;
        }
    }

    // 4. Hiển thị thông tin nhân viên
    public void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
        System.out.println("---------------------");
    }
}
