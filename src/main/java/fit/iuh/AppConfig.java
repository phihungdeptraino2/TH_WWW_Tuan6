package fit.iuh;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration // Báo cho Spring biết đây là file cấu hình
public class AppConfig {

    @Bean // Báo cho Spring biết đây là 1 bean (đối tượng)
    public Address address() {
        // Tạo và trả về 1 đối tượng Address
        return new Address("Hà Nội", "Hoàn Kiếm", "Việt Nam");
    }

    @Bean
    public Employee employee() {
        // Tạo 1 Employee và "tiêm" bean address() ở trên vào
        // Đây là Constructor Injection
        return new Employee(103, "Lê Văn C", address());
    }

    // Bạn cũng có thể làm Setter Injection bằng Java-based
    @Bean
    public Employee employeeSetter() {
        Employee emp = new Employee();
        emp.setId(104);
        emp.setName("Phạm Thị D");
        emp.setAddress(address()); // Gọi hàm setAddress
        return emp;
    }
}