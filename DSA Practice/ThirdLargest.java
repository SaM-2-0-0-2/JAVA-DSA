import java.util.Arrays;
public class ThirdLargest{ 
    public static void main(String[] args) {
        int arr[] = {1,0,2};
        System.out.println("Array:" + Arrays.toString(arr));
        System.out.println("Max, SecondMax & ThirdMax:" + Arrays.toString(FindSecLarg(arr)));
    }
    public static int[] FindSecLarg(int[] arr){
        if(arr.length<3) return null;
        int max = Integer.MIN_VALUE, secmax = Integer.MIN_VALUE, thirdmax = Integer.MIN_VALUE;   
        if(arr.length==3){
            if(arr[0]>arr[1] && arr[0]>arr[1]){
                max = arr[0];
                if(arr[1]>arr[2]){
                    secmax = arr[1];
                    thirdmax = arr[2];
                } else {
                    secmax = arr[2];
                    thirdmax = arr[1];
                }
            } else if(arr[1]>arr[0] && arr[1]>arr[2]){
                max = arr[1];
                if(arr[0]>arr[2]){
                    secmax = arr[0];
                    thirdmax = arr[2];
                } else {
                    secmax = arr[2];
                    thirdmax = arr[0];
                }
            } else if(arr[2]>arr[1] && arr[2]>arr[0]) {
                max = arr[2];
                if(arr[1]>arr[0]){
                    secmax = arr[1];
                    thirdmax = arr[0];
                } else {
                    secmax = arr[0];
                    thirdmax = arr[1];
                }
            }
            return new int[]{max,secmax,thirdmax};
        }
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]>max){
                thirdmax = secmax; 
                secmax = max;
                max = arr[i];
            } else if (arr[i]>secmax){
                thirdmax = secmax; 
                secmax = arr[i];
            } else if (arr[i]>thirdmax){
                thirdmax = arr[i];
            }
        }
        return new int[]{max,secmax,thirdmax};
    }
}