import java.util.Arrays;
class LargestElement
{
    public static void main(String args[]){
        int arr[] = new int[]{2,10,1};
        int maxElement = Arrays.stream(arr).summaryStatistics().getMax();
        System.out.println(maxElement);
    }
}