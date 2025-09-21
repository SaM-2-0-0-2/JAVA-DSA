import java.util.HashSet;
public class ContainsDuplicate {
    public static void main(String[] args) {
        int Array[] = {1,2,3,4,2};
        System.out.println("Contains Duplicate: " + (CheckDuplicate(Array)?"yes":"no"));
    }

    public static boolean CheckDuplicate(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for(int i=0; i<nums.length;i++){
            if(set.contains(nums[i])){
                return true;
            }
            set.add(nums[i]);
        }
        return false;
    }
}
