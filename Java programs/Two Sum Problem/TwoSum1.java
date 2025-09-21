//Two pointer techique
import java.util.Arrays;
public class TwoSum1{
    public static void main (String[] args){
        int arr[] = new int[]{-1,2,3,56,0,9};
        int target = 58;
        System.out.println(Arrays.toString(twosum(arr,target))); 
    }

    public static int[] twosum(int[] num, int t){
        int left = 0, right = num.length-1;
        int[][] Pair = new int[num.length][2];
        for (int i = 0; i < num.length; i++) {
            Pair[i][0] = num[i];
            Pair[i][1] = i;            
        }

        //for sorting 1st column of 2D array
        Arrays.sort(Pair, (a,b) -> Integer.compare(a[0], b[0]));

        while (left < right) {
            if(Pair[left][0] + Pair[right][0] == t){
                return new int[]{Pair[left][1],Pair[right][1]};
            } else if (left < t) {
                left++;
            } else {
                right--;
            }
        }
        System.out.println("Target Not Achieved");
        return null;
    }
}