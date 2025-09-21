import java.util.Arrays;

public class RemoveElement {
    public static void main(String[] args) {
        int Array[] = {1, 5, 6, 5, 7, 9, 5, 2, 0, 7, 3, 4, 5, 8};
        int target = 5;
        System.out.println("Original Array: " + Arrays.toString(Array));
        int newlength = RemEle(Array, target);
        System.out.print("Array after removal of " + target + ": ");
        for (int i = 0; i <= newlength; i++) {
            System.out.print(Array[i] + " ");
        }
    }
    
    public static int RemEle(int[] Ar, int t){
        int nl = 0;
        for (int i = 0; i < Ar.length; i++) {
            if(Ar[i] != t){
                Ar[nl++] = Ar[i];
            }
        }
        return nl;
    }
}
