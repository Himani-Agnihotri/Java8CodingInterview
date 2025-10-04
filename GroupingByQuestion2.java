import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class GroupingByQuestion2 {

    public static void main(String args[]) {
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

        Map<Integer, Set<Employee>> empResult =  empList.stream().collect(Collectors.groupingBy(x->x.age, Collectors.toSet()));
        empResult.forEach((x,y) ->
        {
            System.out.println(x+ " ");
            y.forEach(z->System.out.println(z.getName()+ " "));
        });

    }
}