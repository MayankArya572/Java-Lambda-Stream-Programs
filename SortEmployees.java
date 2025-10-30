import java.util.*;

class Employee {
    int id;
    String name;
    int age;
    double salary;

    Employee(int id, String name, int age, double salary) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.salary = salary;
    }

    @Override
    public String toString() {
        return id + " - " + name + " - " + age + " years - $" + salary;
    }
}

public class SortEmployees {
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();
        employees.add(new Employee(101, "John", 25, 50000));
        employees.add(new Employee(102, "Alice", 30, 60000));
        employees.add(new Employee(103, "Bob", 22, 45000));
        employees.add(new Employee(104, "David", 28, 55000));

        System.out.println("Original List:");
        employees.forEach(System.out::println);

        // Sort by Name
        System.out.println("\nSorted by Name:");
        employees.sort((e1, e2) -> e1.name.compareTo(e2.name));
        employees.forEach(System.out::println);

        // Sort by Age
        System.out.println("\nSorted by Age:");
        employees.sort((e1, e2) -> Integer.compare(e1.age, e2.age));
        employees.forEach(System.out::println);

        // Sort by Salary
        System.out.println("\nSorted by Salary:");
        employees.sort((e1, e2) -> Double.compare(e1.salary, e2.salary));
        employees.forEach(System.out::println);
    }
}
