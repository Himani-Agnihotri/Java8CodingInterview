import java.util.stream.Collectors;
import java.util.*;

public class GroupingByQuestion1 {
    public static void main(String args[]) {
        Employee emp1 = new Employee("himani",29);
        Employee emp2 = new Employee("harshita",29);
        Employee emp3 = new Employee("scoopy",31);
        Employee emp4 = new Employee("rahul",19);
        Employee emp5 = new Employee("prashant",32);

        List<Employee> empList = new ArrayList<>();
        empList.add(emp1);
        empList.add(emp2);
        empList.add(emp3);
        empList.add(emp4);
        empList.add(emp5);

        Map<Integer,List<Employee>> result =  empList.stream().collect(Collectors.groupingBy(x->x.age));
        result.forEach((x,y) ->
        {
            System.out.println(x+ " ");
            y.forEach(z->System.out.println(z.getName()+ " "));
        });
    }
}
