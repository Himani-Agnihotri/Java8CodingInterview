import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class SecondLargestElement {
    public static void main(String args[]){
        int arr[] = new int[]{10,3,20,-1,8,20};
        /*List<Integer> res = Arrays.stream(arr).distinct().sorted().boxed().collect(Collectors.toUnmodifiableList());
        List<Integer> res1 = res.stream().skip(res.size()-2).limit(1).collect(Collectors.toUnmodifiableList());
        res1.forEach(x-> System.out.println(x));*/

        Optional<Integer> result = Arrays.stream(arr)
                .distinct()
                .boxed()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst();
        System.out.println(result.orElse(-1));
    }
}

