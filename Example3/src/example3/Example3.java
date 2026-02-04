package example3;

public class Example3 {

    public static void main(String[] args) {
        MyDate d = new MyDate();

        d.setMonth(5);
        d.setMonth("May");

        System.out.println("Month = " + d.month);
    }
}
