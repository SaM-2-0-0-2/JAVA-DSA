public class LSWRCBoolArr {
    public static void main(String[] args) {
        String S = "abcabcdabc";
        System.out.println("Length of longest substring without repeating characters in " + S + ": " + FindLSRWC(S));
    }
    public static int FindLSRWC(String S){
        int i = 0,maxlength = 0;
        boolean finder[] = new boolean[256];
        for (int j = 0; j < S.length(); j++) {
            while(finder[S.charAt(j)]){
                finder[S.charAt(i)] = false;
                i++;
            }
            finder[S.charAt(j)] = true;
            maxlength = Math.max(maxlength, j-i+1);
        }
        return maxlength;
    }
}
