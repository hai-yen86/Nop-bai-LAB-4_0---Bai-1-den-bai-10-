package lab4.bai8;

public class Department {

    // 1. Thuộc tính
    private String deptName;
    private Employee employee;   // kết tập (HAS-A)

    // 2. Constructor
    public Department(String deptName, Employee employee) {
        this.deptName = deptName;
        this.employee = employee;
    }

    // 3. Hiển thị thông tin phòng ban
    public void display() {
        System.out.println("Department: " + deptName);
        System.out.println("Employee ID: " + employee.getId());
        System.out.println("Employee Name: " + employee.getName());
        System.out.println("----------------------");
    }
}
