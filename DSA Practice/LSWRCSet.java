import java.util.HashSet;
public class LSWRCSet {
    public static void main(String[] args) {
        String S = "abcabcdabc";
        System.out.println("Length of longest substring without repeating characters in " + S + ": " + FindLSRWC(S));
    }
    public static int FindLSRWC(String S){
        HashSet<Character> Set = new HashSet<>();
        int maxlength = 0, i = 0;  
        for (int j = 0; j < S.length(); j++) {
            while(Set.contains(S.charAt(j))){
                Set.remove(S.charAt(i));
                i++;
            }
            Set.add(S.charAt(i));
            maxlength = Math.max(maxlength, j-i+1);
        }
        return maxlength;
    }
}
