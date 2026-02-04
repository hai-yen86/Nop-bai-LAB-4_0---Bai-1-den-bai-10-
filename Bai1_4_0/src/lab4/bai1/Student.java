package lab4.bai1;

public class Student {
    // 1. Thuộc tính private
    private String id;
    private String name;
    private double score;

    // 2. Constructor không tham số
    public Student() {
    }

    // 3. Getter & Setter
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    // 4. Kiểm tra đậu / rớt
    public boolean isPass() {
        return score >= 5;
    }

    // 5. Hiển thị thông tin
    public void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Score: " + score);
        System.out.println("Result: " + (isPass() ? "PASS" : "FAIL"));
    }
}
