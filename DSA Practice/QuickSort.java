import java.util.Arrays;
public class QuickSort {
    public static void main(String[] args) {
        int arr[] = {4, 3, 1, 2, 5, 9, 7, 10, 6};
        System.out.println("Original Array: " + Arrays.toString(arr));
        Quicksort(arr, 0, arr.length-1);
        System.out.println("Sorted Array: " + Arrays.toString(arr));
    }
    
    public static void Quicksort(int[] arr, int low, int high){
        if(low<high){
            int pi = partition(arr, low, high);
            Quicksort(arr, low, pi-1);
            Quicksort(arr, pi+1, high);
        }
    }

    public static int partition(int[] arr, int low, int high){
        int pivot = arr[high];
        int i = low-1;
        int temp;
        for (int j = low; j<=high; j++) {
            if(arr[j]<pivot){
                i++;
                temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        temp = arr[high];
        arr[high] = arr[i+1];
        arr[i+1] = temp;
        return i+1;
    }
}
