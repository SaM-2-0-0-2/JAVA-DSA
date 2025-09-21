import java.util.Arrays;
public class InsertionSort {
    public static void main(String[] args) {
        int Arr[] = {9,6,2,3,5,8};
        System.out.println("Original Array: " + Arrays.toString(Arr));
        Insertionsort(Arr);
        System.out.println("Sorted Array: " + Arrays.toString(Arr));    
    }
    public static void Insertionsort(int[] Arr){
        for (int i = 1; i < Arr.length; i++) {
            int Key = Arr[i];
            for (int j=i-1; j>=0 && Arr[j]>Key ; j--) {
                Arr[j] = Arr[j] ^ Arr[j+1];
                Arr[j+1] = Arr[j] ^ Arr[j+1];
                Arr[j] = Arr[j] ^ Arr[j+1];
            }
        }
    }
}
