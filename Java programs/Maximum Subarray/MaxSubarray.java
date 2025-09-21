//Naive Approach (2 for loops) {Time Complexity: O(n^2)}
public class MaxSubarray {
    public static void main(String[] args){
        int arr[] = {1,-1,2,4,-78,-29,2,-11,35,59};
        System.out.println("Maximum Sum:" + MaximumSubArray(arr));
    }

    public static int MaximumSubArray(int[] num){
        int sum=0;
        for (int i = 0; i < num.length; i++) {
            int currsum=0;
            for (int j = i; j < num.length; j++) {
                currsum += num[j];
                sum = Math.max(sum,currsum);
            }
        }
        return sum;
    }
}