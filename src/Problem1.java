import java.time.LocalDate;

public class Problem1 {
    public static void main(String[] args) {
        Person p = new Person("Alice", "1 Main St", "123-4567", "alice@gmail.com");

        Student s = new Student(
                "Bob ", "2 Main St", "222-2222", "bob@gmail.com",
                Student.SOPHOMORE
        );

        Employee e = new Employee(
                "Cara ", "3 Main St", "333-3333", "cara@gmail.com",
                "Office 101", 65000.00, LocalDate.of(2022, 5, 10)
        );

        Faculty f = new Faculty(
                "Cybersecurity ", "4 Main St", "444-4444", "dan@gmail.com",
                "Office 202", 90000.00, LocalDate.of(2020, 8, 20),
                "Mon/Wed 10-12", "Professor"
        );

        Staff st = new Staff(
                "Eve Staff", "5 Main St", "555-5555", "eve@gmail.com",
                "Office 303", 52000.00, LocalDate.of(2023, 1, 3),
                "Administrator"
        );

        System.out.println(p.toString());
        System.out.println(s.toString());
        System.out.println(e.toString());
        System.out.println(f.toString());
        System.out.println(st.toString());
    }
}