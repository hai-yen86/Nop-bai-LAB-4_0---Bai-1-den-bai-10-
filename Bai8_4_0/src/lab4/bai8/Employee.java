package lab4.bai8;

public class Employee {

    // 1. Thuộc tính
    private int id;
    private String name;

    // 2. Constructor
    public Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }

    // 3. Getter
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}
