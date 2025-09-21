import java.util.Arrays;
public class SelectionSort {
    public static void main(String[] args) {
        int Arr[] = {9,2,4,1,11,72,60,52,0,3,5};
        System.out.println("Original Array: " + Arrays.toString(Arr));
        Selectionsort(Arr);
        System.out.println("Sorted Array: " + Arrays.toString(Arr));
    }
    public static int[] Selectionsort(int[] Arr){
        for (int i = 0; i < Arr.length-1; i++) {
            int min_index = i;
            for (int j = i+1; j < Arr.length; j++) {
                if(Arr[min_index]>Arr[j]){
                    min_index = j;
                }
            } 
            if(min_index != i){
                Arr[i] = Arr[i] + Arr[min_index];
                Arr[min_index] = Arr[i] - Arr[min_index];
                Arr[i] = Arr[i] -  Arr[min_index];
            }
        }
        return Arr;
    }
}
