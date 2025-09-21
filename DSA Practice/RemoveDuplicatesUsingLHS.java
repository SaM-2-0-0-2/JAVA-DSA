import java.util.Arrays;
import java.util.LinkedHashSet;
public class RemoveDuplicatesUsingLHS {
    public static void main(String[] args) {
        int arr[] = {1,2,2,3,4,5,5,6,7};
        System.out.println(Arrays.toString(removeDupes(arr)));
    }

    public static int[] removeDupes(int[] arr){
        LinkedHashSet<Integer> lhs = new LinkedHashSet<>();
        for(int i=0; i<arr.length; i++){
            lhs.add(arr[i]);
        }
        int array[] = new int[lhs.size()];
        int i=0;
        for(Integer num : lhs) {
            array[i++] = num;
        }

        return array;
    }
}
