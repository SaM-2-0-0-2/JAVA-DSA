public class MaxSubarray {
    public static void main(String[] args) {
        int arr[] = {2, 3, -8, 7, -1, 2, 3};
        System.out.println("Maximum Sum: " + MaxSubarraySum(arr));
    }    

    public static int MaxSubarraySum(int[] arr){
        int maxsum=arr[0], tempmax=arr[0];
        for (int i = 0; i < arr.length; i++) {
            tempmax = Math.max(tempmax + arr[i], arr[i]);
            maxsum= Math.max(tempmax,maxsum);
        }
        return maxsum;
    }
}
