package streamoperations2;

import java.util.List;
import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Main {

    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
                new Employee(1, "Amit", "Tech"),
                new Employee(2, "Neha", "HR"),
                new Employee(3, "Rahul", "Tech"),
                new Employee(4, "Priya", "Finance"),
                new Employee(5, "Vikas", "Tech"),
                new Employee(6, "Sneha", "Marketing"),
                new Employee(7, "Arjun", "Tech")
        );

        Function<Employee,Integer> f1=(emp)->emp.getId();
        Function<Employee,String> f2=(emp)->emp.getName();

        Map<Integer,String> employeeMap=employees.stream()
                        .collect((Collectors.toMap(f1,f2)));

        System.out.println(employeeMap);
    }
}
