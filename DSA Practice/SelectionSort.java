import java.util.Arrays;
public class SelectionSort {
    
    public static void main(String[] args) {
        int Arr[] = {9,6,2,3,5,8};
        System.out.println("Original Array: " + Arrays.toString(Arr));
        Selectionsort(Arr);
        System.out.println("Sorted Array: " + Arrays.toString(Arr));    
    }

    public static void Selectionsort(int[] Arr){
        int min_index;
        for (int i = 0; i < Arr.length-1; i++) {
            min_index = i;
            for (int j = i+1; j < Arr.length; j++) {
                if(Arr[j]<Arr[min_index]){
                    min_index = j;
                }
            }
            if(min_index!=i){
                Arr[min_index] = Arr[min_index] ^ Arr[i];
                Arr[i] = Arr[min_index] ^ Arr[i];
                Arr[min_index] = Arr[min_index] ^ Arr[i];
            }
        }
    }
}
