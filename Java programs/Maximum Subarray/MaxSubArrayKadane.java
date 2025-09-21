//Kadane's Algorithm {Time Complexity: O(n)}
public class MaxSubArrayKadane {
    public static void main(String[] args){
        int[] arr = {1,-1,2,4,-78,-29,2,-11,35,59};
        System.out.println("Maximum Sum: " + MaxSubArr(arr)); 
    }
    public static int MaxSubArr(int[] num){
        int result = 0, tempmax = 0;
        for (int i = 0; i < num.length; i++) {
            tempmax = Math.max(tempmax + num[i], num[i]);
            result = Math.max(result, tempmax);
        }
        return result;
    }
}
