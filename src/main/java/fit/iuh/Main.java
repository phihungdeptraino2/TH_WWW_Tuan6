package fit.iuh;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

//public class Main {
//    public static void main(String[] args) {
//        // 1. Nạp file cấu hình beans.xml
//        ApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");
//
//        // 2. Lấy bean 'employee1' (Constructor Injection)
//        Employee emp1 = (Employee) context.getBean("employee1");
//        System.out.println("--- Dùng Constructor Injection ---");
//        System.out.println(emp1);
//
//        // 3. Lấy bean 'employee2' (Setter Injection)
//        Employee emp2 = (Employee) context.getBean("employee2");
//        System.out.println("\n--- Dùng Setter Injection ---");
//        System.out.println(emp2);
//    }
//}


public class Main {
    public static void main(String[] args) {
        // 1. Nạp class cấu hình AppConfig.java
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        // 2. Lấy bean 'employee' (theo tên hàm)
        Employee emp1 = (Employee) context.getBean("employee");
        System.out.println("--- Dùng Java-Config (Constructor) ---");
        System.out.println(emp1);

        // 3. Lấy bean 'employeeSetter'
        Employee emp2 = (Employee) context.getBean("employeeSetter");
        System.out.println("\n--- Dùng Java-Config (Setter) ---");
        System.out.println(emp2);
    }
}