import java.util.HashMap;
public class MajorityElementMap {
    public static void main(String[] args){
        int nums[] = {1,1,2,1,1,7,6,1,8,1};
        System.out.println("Majority Element: " + FindMajorityElement(nums));
    }    
    public static int FindMajorityElement(int[] nums){
        HashMap<Integer, Integer> cmap = new HashMap<>();
        for (int i=0; i<nums.length; i++) {
            cmap.put(nums[i],cmap.getOrDefault(nums[i],0)+1);            
            if(cmap.get(nums[i])>nums.length/2) return nums[i];
        }
        return -1;
    }
}
