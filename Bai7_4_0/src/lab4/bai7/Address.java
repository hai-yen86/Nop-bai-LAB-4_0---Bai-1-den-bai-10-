package lab4.bai7;

public class Address {

    // 1. Thuộc tính
    private String street;
    private String city;

    // 2. Constructor
    public Address(String street, String city) {
        this.street = street;
        this.city = city;
    }

    // 3. Getter
    public String getStreet() {
        return street;
    }

    public String getCity() {
        return city;
    }
}
