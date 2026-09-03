package Arrays.Easy;
import java.util.Arrays;

public class LargestElement {
    public static void main(String[] args) {
        int arr[] = {10, 7, 8, 9, 1, 5};
        System.out.println("Largest Element in " + Arrays.toString(arr) + " is: " + findLargest(arr));
    }    

    public static int findLargest(int[] arr){
        int max=arr[0];
        for(int i=1; i<arr.length; i++){
            if(max<arr[i]) max = arr[i];
        }
        return max;
    }
}
