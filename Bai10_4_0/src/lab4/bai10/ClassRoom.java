package lab4.bai10;

public class ClassRoom {

    // Thuộc tính private
    private String className;
    private Teacher teacher;

    // Constructor 1: chỉ có tên lớp
    public ClassRoom(String className) {
        this.className = className;
    }

    // Constructor 2: đầy đủ
    public ClassRoom(String className, Teacher teacher) {
        this.className = className;
        this.teacher = teacher;
    }

    // Hiển thị thông tin lớp học
    public void display() {
        System.out.println("Class Name: " + className);
        if (teacher != null) {
            System.out.println("Teacher Name: " + teacher.getName());
            System.out.println("Specialization: " + teacher.getSpecialization());
        } else {
            System.out.println("No teacher assigned");
        }
        System.out.println("----------------------");
    }
}
