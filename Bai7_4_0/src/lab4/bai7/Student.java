package lab4.bai7;

public class Student {

    // 1. Thuộc tính
    private String id;
    private String name;
    private Address address;   // kết tập (HAS-A)

    // 2. Constructor
    public Student(String id, String name, Address address) {
        this.id = id;
        this.name = name;
        this.address = address;
    }

    // 3. Hiển thị thông tin sinh viên
    public void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Street: " + address.getStreet());
        System.out.println("City: " + address.getCity());
        System.out.println("----------------------");
    }
}
