package fit.iuh;

public class Address {
    private String city;
    private String state;
    private String country;

    // BẮT BUỘC: Tạo constructor (Hàm khởi tạo)
    // Bạn có thể tạo 1 constructor rỗng và 1 constructor đầy đủ
    public Address() {
    }

    public Address(String city, String state, String country) {
        this.city = city;
        this.state = state;
        this.country = country;
    }

    // BẮT BUỘC: Tạo getter và setter
    // (Trong IntelliJ: nhấn Alt + Insert -> Getter and Setter -> chọn cả 3)
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    public String getState() { return state; }
    public void setState(String state) { this.state = state; }
    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }

    @Override
    public String toString() {
        return "Address{" +
                "city='" + city + '\'' +
                ", state='" + state + '\'' +
                ", country='" + country + '\'' +
                '}';
    }
}
