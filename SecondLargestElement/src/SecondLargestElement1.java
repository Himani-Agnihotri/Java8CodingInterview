import java.util.Arrays;
import java.util.Comparator;
import java.util.Optional;

public class SecondLargestElement1 {
    public static void main(String args[]){
        int arr[] = new int[]{10,3,20,-1,8,20};
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;
        int result = Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>largest){
                largest=arr[i];
            }
        }
        for(int i=0;i< arr.length;i++){
            if(arr[i]>secondLargest&&arr[i]!=largest){
                secondLargest=arr[i];
            }
            result=max(secondLargest,result);
        }

    }

    public static int max(int a,int b){
        if(a>b){
            return a;
        }
        return b;
    }
}
