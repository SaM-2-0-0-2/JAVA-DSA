import java.util.Arrays;
public class BubbleSort {
    public static void main(String[] args){
        int arr[] = {8,5,3,2,7};
        System.out.println("Original Array: " + Arrays.toString(arr));
        Bubblesort(arr);
        System.out.println("Sorted Array: " + Arrays.toString(arr));
    }
    public static int[] Bubblesort(int[] Arr){
        int n = Arr.length-1;
        boolean swap;
        for (int i = 0; i < n-1; i++) {
            swap = false;
            for (int j = 0; j < n-i; j++) {
                if(Arr[j+1]<Arr[j]){
                    Arr[j+1] = Arr[j+1] + Arr[j];
                    Arr[j] = Arr[j+1] - Arr[j];
                    Arr[j+1] = Arr[j+1] - Arr[j];
                    swap = true;
                }
            }
            if(swap == false){
                break;
            }
        } 
        return Arr;
    }
}
