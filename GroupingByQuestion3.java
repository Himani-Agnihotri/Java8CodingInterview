import java.util.*;
import java.util.stream.Collectors;

public class GroupingByQuestion3 {
    public static void main(String args[]){
        Employee emp1 = new Employee("himani",29);
        Employee emp2 = new Employee("harshita",29);
        Employee emp3 = new Employee("himani",29);
        Employee emp4 = new Employee("rahul",19);
        Employee emp5 = new Employee("prashant",32);

        List<Employee> empList = new ArrayList<>();
        empList.add(emp1);
        empList.add(emp2);
        empList.add(emp3);
        empList.add(emp4);
        empList.add(emp5);

        Map<Integer, Set<Employee>> empSet =  empList.stream().collect(Collectors.groupingBy(x->x.age, TreeMap::new,Collectors.toSet()));
        empSet.forEach((x,y)->{
            System.out.println(x);
            y.stream().forEach(z -> System.out.print(z.name));
            System.out.println();
            });

        empSet.forEach((x,y)->{
            System.out.println(x);
            String names = y.stream().map(z->z.name).collect(Collectors.joining(" "));
            System.out.println(names);
        });

    }
}
