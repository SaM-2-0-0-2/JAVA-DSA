import java.util.Arrays;
import java.util.HashMap;

public class TwoSum_Hashtable{
    public static void main(String[] args){
        int Arr[] = {12,24,167,4,5,6,21,10,42};
        int t = 188;
        int[] Arr1 = TwoSum(Arr, t);
        
        if(Arr1 != null)
            System.out.println("Indices: " + Arrays.toString(Arr1));
        else 
            System.out.println(t + " not found in given array.");
    }

    public static int[] TwoSum(int[] Arr, int val){
        HashMap<Integer,Integer> map =  new HashMap<>();
        for (int i = 0; i < Arr.length; i++) {
            int complement = val - Arr[i];
            if(map.containsKey(complement)){
                return new int[]{map.get(complement), i};
            }
            map.put(Arr[i],i);
        }
        return null;
    }
}