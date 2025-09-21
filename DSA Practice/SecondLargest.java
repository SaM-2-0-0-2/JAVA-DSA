import java.util.Arrays;
public class SecondLargest{ 
    public static void main(String[] args) {
        int arr[] = {1,0,2,5,8,9,12,3,10,6};
        System.out.println("Array:" + Arrays.toString(arr));
        System.out.println("Max and SecondMax:" + Arrays.toString(FindSecLarg(arr)));
    }
    public static int[] FindSecLarg(int[] arr){
        if(arr.length<2) return null;
        int max = Integer.MIN_VALUE, secmax = Integer.MIN_VALUE;   
        if(arr.length==2){
            if(arr[1]>arr[0]) return new int[]{arr[1],arr[0]};
            else return new int[]{arr[0],arr[1]};
        }
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]>max){
                secmax = max;
                max = arr[i];
            } else if (arr[i]>secmax){
                secmax = arr[i];
            }
        }
        return new int[]{max,secmax};
    }
}