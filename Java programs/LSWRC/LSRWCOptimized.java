//optimized version - Constant space
public class LSRWCOptimized {
    public static void main(String[] args) {
        String S = "testcae";
        int maxlength = LongestSubstringLength(S);
        System.out.println(" Length of longest Substring in \"" + S +"\" :" + maxlength); 
    }    
    public static int LongestSubstringLength(String s){
        
        //Special Case Handling
        if(s.length()==0 || s==null)
            return 0;
        else if(s.length()==1)
            return 1;
        
        int result = 0, i=0;
        boolean finder[] = new boolean[256];
        for (int j = 0; j < s.length(); j++) {
            while(finder[s.charAt(j)]){
                finder[s.charAt(i)] = false;
                i++;
            }
            finder[s.charAt(j)] = true;
            result = Math.max(result, j-i+1);
        }
        return result;
    }
}
