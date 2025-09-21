import java.util.Arrays;
public class TwoSum_TwoPointer {
    public static void main(String[] args){
        int[] Arr = {4, 5, 6, 10, 12, 21, 24, 42, 167};
        int target = 54;
        int[] res = TwoSum(Arr, target);

        if(res!=null)   
            System.out.println("Indices: " + Arrays.toString(res));
        else  
            System.out.println(target + " not found in given array.");    
    
    }

    public static int[] TwoSum(int[] Arr, int val){
        int left = 0, right = Arr.length-1;
        while(left<right){
            int sum = Arr[left] + Arr[right];
            if(sum == val){
                return new int[]{left, right};
            } else if (sum < val){
                left++;
            } else {
                right--;
            }
        }
        return null;
    }
}
