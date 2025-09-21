public class PalindromeString1 {
    public static void main(String[] args) {
        String str = "madam";
        System.out.println(str + " is palindrome? : " + isPalindrome(str));
    }

    public static boolean isPalindrome(String str){
        int low = 0, high = str.length()-1;
        while(low<=high){
            if (str.charAt(low)  != (str.charAt(high))) {
                return false;
            }
            low++;
            high--;
        }
        return true;
    }
}
