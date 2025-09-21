import java.util.*;
public class PalindromeString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the String to be checked: ");
        String s = sc. nextLine();
        System.out.println(s + (ispalindrome(s)? " is a palindrome string":" is not a palindrome string"));
        sc.close();
    }

    public static boolean ispalindrome(String S){
        for (int i = 0; i < S.length()/2; i++) {
            if(S.charAt(i)!=S.charAt(S.length()-i-1)){
                return false;
            }
        }
        return true;
    }
}
