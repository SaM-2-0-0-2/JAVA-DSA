public class MajorityElementBestApproach {
    public static void main(String[] args) {
        int nums[] = {1, 1, 5, 1, 3, 6, 1, 1, 9, 1, 2, 1, 7};
        System.out.println("Majority Element: " + FindMajorityElement(nums));
    }
    public static int FindMajorityElement(int[] nums){
        //Moore's Voting Algorithm
        int candidate =-1, count = 0;
        for (int i = 0; i < nums.length; i++) {
            if(count==0){
                candidate = nums[i];
                count = 1;
            } else if (candidate==nums[i]){
                count++;
            } else {
                count--;
            }
        }
        if(count==nums.length)  return candidate;

        count = 0;
        for (int num : nums) {
            if(num==candidate) count++;   
        }
        
        if(count>nums.length/2){
            return candidate;
        } else {
            return -1;
        }
    }
}
