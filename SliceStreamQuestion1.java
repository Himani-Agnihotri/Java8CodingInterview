import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class SliceStreamQuestion1 {
    public static void main(String args[]){
        Employee emp1 = new Employee("himani",29);
        Employee emp2 = new Employee("harshita",24);
        Employee emp3 = new Employee("scoopy",31);

        List<Employee> employeeList= new ArrayList<>();
        employeeList.add(emp1);
        employeeList.add(emp2);
        employeeList.add(emp3);

        List<Integer> ages = employeeList.stream().map(x->x.age).sorted().collect(Collectors.toUnmodifiableList());
        ages.forEach(x-> System.out.print(x+" "));

        // Find second and third youngest employee
        List<Integer> result =ages.stream().skip(1).limit(2).collect(Collectors.toUnmodifiableList());
        System.out.println("Second Youngest Employee is: "+ result.get(0));
        System.out.println("Third Youngest Employee is: "+ result.get(1));

    }
}
