package lab4.bai10;

public class Teacher {

    // Thuộc tính private
    private String name;
    private String specialization;

    // Constructor
    public Teacher(String name, String specialization) {
        this.name = name;
        this.specialization = specialization;
    }

    // Getter & Setter
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }
}
