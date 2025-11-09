package fit.iuh;

public class Employee {
    private int id;
    private String name;
    private Address address; // Employee có một đối tượng Address

    // BẮT BUỘC: Tạo constructor
    // Bạn sẽ cần cả 2 loại constructor này cho 2 cách làm (Setter và Constructor)
    public Employee() {
    }

    public Employee(int id, String name, Address address) {
        this.id = id;
        this.name = name;
        this.address = address;
    }

    // BẮT BUỘC: Tạo getter và setter
    // (Nhấn Alt + Insert -> Getter and Setter -> chọn cả 3)
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Address getAddress() { return address; }
    public void setAddress(Address address) { this.address = address; } // Rất quan trọng cho Setter Injection

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", address=" + address + // In cả thông tin address
                '}';
    }
}
