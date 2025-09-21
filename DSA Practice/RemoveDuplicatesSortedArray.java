import java.util.Arrays;
public class RemoveDuplicatesSortedArray {
    public static void main(String[] args) {
        int IntArr[] = {0, 1, 1, 2, 3, 3, 4, 5, 5, 6, 7, 7, 8, 8, 9}; 
        System.out.println("Original Array" + Arrays.toString(IntArr));
        int newlength = RemoveDuplicates(IntArr);
        System.out.println("Array with Duplicates removed: ");
        for (int i = 0; i < newlength; i++) {
            System.out.print(IntArr[i] + " ");
        }
    }

    public static int RemoveDuplicates(int[] Arr){
        int newlength = 1;
        for (int i = 1; i < Arr.length; i++) {
            if(Arr[i] != Arr[i-1]){
                Arr[newlength++] = Arr[i];
            }
        }
        return newlength;
    }
}
