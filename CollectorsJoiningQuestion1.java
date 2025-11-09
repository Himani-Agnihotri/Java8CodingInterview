import java.util.stream.Collectors;
import java.util.*;

public class CollectorsJoiningQuestion1 {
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

        String names = empList.stream().map(x->x.name.toUpperCase()).collect(Collectors.joining(" ,"));
        System.out.println(names);

    }
}
