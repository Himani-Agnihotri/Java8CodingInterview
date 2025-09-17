import java.util.stream.Collectors;
import java.util.*;

public class GroupingByQuestion1 {
    public static void main(String args[]){
        Employee emp1 = new Employee("himani",29);
        Employee emp2 = new Employee("himani",30);
        Employee emp3 = new Employee("harshita",25);
        Employee emp4 = new Employee("rahul",29);

        List<Employee> empList = new ArrayList<>();
        empList.add(emp1);
        empList.add(emp2);
        empList.add(emp3);
        empList.add(emp4);

        Map<Integer,Set<Employee>> res = empList.stream().collect(Collectors.groupingBy(emp -> emp.getAge(), TreeMap::new,Collectors.toSet()));
        res.forEach((x,y) -> {
            System.out.println(x);
            y.forEach(employee -> System.out.println(employee.getName()));
        });

        /*for (Map.Entry<Integer, Set<Employee>> entry : res.entrySet()) {
            Integer age = entry.getKey();
            List<Employee> employees = entry.getValue();

            System.out.println("Employees with age: " + age);
            for (Employee emp : employees) {
                System.out.println(emp);
            }
        }*/
    }
}
