public class PalindromeNumber {
    public static void main(String[] args) {
        int x = 12121;
        System.out.println(x + (ispalindrome(x)? " is palindrome no.":" is not a palindrome no."));
    }    

    public static boolean ispalindrome(int x){
        if(x<0 || (x%10==0 && x!=0))   return false;
        int revnum = 0, temp = x;
        while(x>0){
            revnum = revnum * 10 + x % 10;
            x = x/10;
        }
        return (revnum==temp)?true:false;
    }
}
