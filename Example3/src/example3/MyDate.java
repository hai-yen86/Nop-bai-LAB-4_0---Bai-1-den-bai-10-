package example3;

public class MyDate {
    int year;
    int month;
    int day;

    // set tháng bằng số
    public boolean setMonth(int m) {
        if (m >= 1 && m <= 12) {
            this.month = m;
            return true;
        }
        return false;
    }

    // set tháng bằng chuỗi
    public boolean setMonth(String s) {
        if (s.equalsIgnoreCase("September")) {
            this.month = 9;
            return true;
        }
        return false;
    }
}
