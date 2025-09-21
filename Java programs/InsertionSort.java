import java.util.Arrays;
public class InsertionSort {
    public static void main(String[] args) {
        int Arr[] = {15,5,3,11,1,0};
        System.out.println("Original Array: " + Arrays.toString(Arr));
        Insertionsort(Arr);
        System.out.println("Sorted Array: " + Arrays.toString(Arr));
    }
    public static int[] Insertionsort(int Arr[]){
        for (int i = 1; i < Arr.length; i++) {
            int key = Arr[i];
            for (int j=i-1; j>=0 && Arr[j]>key; j--) {
                Arr[j+1] = Arr[j+1] ^ Arr[j];
                Arr[j] = Arr[j+1] ^ Arr[j];
                Arr[j+1] = Arr[j+1] ^ Arr[j];
            }
        }
        return Arr;
    }
}
