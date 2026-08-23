import java.util.Arrays;
public class QuickSort{
    public static void main(String[] args) {
        int arr[] = {10, 7, 8, 9, 1, 5};
        System.out.println(Arrays.toString(arr));
        quickSort(arr, 0, arr.length-1);
        System.out.println(Arrays.toString(arr));
    }

    public static void quickSort(int[] arr, int low, int high){
        if(low < high){
            int pivot = partition(arr, low, high);
            quickSort(arr, low, pivot-1);
            
            quickSort(arr, pivot+1, high);
        }
    }

    public static int partition(int[] arr, int low, int high){
        int pivot = arr[high], i = low-1;
        for (int j = low; j < high; j++) {
            if(pivot>arr[j]){
                i++;
                swap(arr,j,i);
            }
        }

        swap(arr, i+1, high);
        return i+1;
    }

    public static void swap(int[] arr, int i, int j){
        arr[i] = arr[i] + arr[j];
        arr[j] = arr[i] - arr[j];
        arr[i] = arr[i] - arr[j];
    }
}