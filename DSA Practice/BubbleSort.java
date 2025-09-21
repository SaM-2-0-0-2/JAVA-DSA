import java.util.Arrays;
public class BubbleSort {
    
    public static void main(String[] args) {
        int Arr[] = {9,6,2,3,5,8};
        System.out.println("Original Array: " + Arrays.toString(Arr));
        Bubblesort(Arr);
        System.out.println("Sorted Array: " + Arrays.toString(Arr));    
    }

    public static void Bubblesort(int[] Array){
        int n = Array.length-1;
        boolean swap;
        for (int i = 0; i < n-1; i++) {
            swap = false;
            for (int j = 0; j < n-i; j++) {
                if(Array[j]>Array[j+1]){
                    Array[j] = Array[j] ^ Array[j+1];
                    Array[j+1] = Array[j] ^ Array[j+1];
                    Array[j] = Array[j] ^ Array[j+1];
                    swap = true;
                }
            }
            if(swap==false){
                break;
            }
        }
    }
}