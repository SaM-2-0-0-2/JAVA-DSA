//Approach 1 with extra space
import java.util.HashSet;
public class Longestsubstring {
    public static void main(String[] args) {
       String s = "IAmTestCase";
       int maxlength = LongestSubstringLength(s);
       System.out.println("Length of longest substring in \"" + s + "\" : " + maxlength); 
    }
    public static int LongestSubstringLength(String S){
        //Special Case Handling
        if(S.length()==0)
            return 0;
        else if(S.length()==1)
            return 1;
        
        int result = 0, i = 0, n =  S.length()-1;
        HashSet<Character> set =  new HashSet<>();
        for (int j = 0; j < n; j++) {
            if(!set.contains(S.charAt(j))){
                set.add(S.charAt(j));
                result = Math.max(result, j - i + 1);
            } else {
                while(set.contains(S.charAt(j))){
                    set.remove(S.charAt(i));
                    i++;
                }
                set.add(S.charAt(j));
            }
        }
        return result;
    }
}
