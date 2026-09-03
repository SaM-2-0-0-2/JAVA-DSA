package Arrays.Easy;
import java.util.Arrays;

public class SecondLargestElement {
    public static void main(String[] args) {
        int arr[] = {10, 7, 8, 3, 9, 1, 5};
        System.out.println("Second Largest Element in " + Arrays.toString(arr) + " is: " + findSecondLargest(arr));
        System.out.println("Second Smallest Element in " + Arrays.toString(arr) + " is: " + findSecondSmallest(arr));
    }    

    public static int findSecondLargest(int[] arr){
        if(arr.length==2)
            return arr[0]>arr[1]? arr[1]:arr[0];

        int max=arr[0], secondMax=Integer.MIN_VALUE;
        for(int i=1; i<arr.length; i++){
            if(max<arr[i]){
                secondMax = max;
                max = arr[i];
            } else if(secondMax<arr[i] && arr[i]!=max){
                secondMax = arr[i];
            }
        }
        return secondMax;
    }

    public static int findSecondSmallest(int[] arr){
        if(arr.length==2)
            return arr[0]>arr[1]? arr[1]:arr[0];

        int min=arr[0], secondMin=Integer.MAX_VALUE;
        for(int i=1; i<arr.length; i++){
            if(min>arr[i]){
                secondMin = min;
                min = arr[i];
            } else if(secondMin>arr[i] && arr[i]!=min){
                secondMin = arr[i];
            }
        }
        return secondMin;
    }
}
