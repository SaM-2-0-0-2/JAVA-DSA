public class MissingNumber {
    public static void main(String[] args) {
        int num[] = {1,0,3};
        System.out.println("Missing Number: " + FindMissingnumber(num));

    }
    public static int FindMissingnumber(int[] nums){
        int xor1 = 0, xor2 = 0;
        for (int i = 0; i < nums.length; i++) {
            xor1 ^= nums[i];
        }
        for (int i = 0; i <= nums.length; i++) {
            xor2 ^= i;
        }
        return xor1^xor2;
    }
}