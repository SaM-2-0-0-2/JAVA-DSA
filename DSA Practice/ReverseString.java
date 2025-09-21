import java.util.Arrays;

public class ReverseString {
    public static void main(String[] args) {
        
        
        //string is given
        String s = "hello";
        System.out.println("Original String: " + s);
        System.out.println("Reversed String: " + RevStrStringGiven(s));

        //character array is given
        char[] S = {'h','e','l','l','o'};
        System.out.println("\nOriginal String: " + Arrays.toString(S));
        System.out.println("Reversed String: " + Arrays.toString(RevStrCharArrayGiven(S)));
    }    

    public static String RevStrStringGiven(String S){
        String revstr = "";
        for(int i = 0; i<S.length(); i++){
            revstr = S.charAt(i) + revstr;
        }
        return revstr;
    }

    public static char[] RevStrCharArrayGiven(char[] S){
        int left = 0, right = S.length-1;
        char temp;
        while(left<right) {
                temp = S[left];
                S[left] = S[right];
                S[right] = temp; 
                left++;
                right--;
        }
        return S;
    }
}
