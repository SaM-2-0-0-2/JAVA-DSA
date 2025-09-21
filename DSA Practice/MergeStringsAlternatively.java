
public class MergeStringsAlternatively {
    public static void main(String[] args) {
        String S = "SrnMreAtraiey", T = "tigegdlentvl";
        System.out.println("Merged String: " + MergeStrings(S,T));
    }     
    public static String MergeStrings(String s, String t){
       StringBuilder result = new StringBuilder();
       for (int i = 0; i<s.length() || i<t.length(); i++) {
            if(i<s.length()) result.append(s.charAt(i));
            if(i<t.length()) result.append(t.charAt(i));
       } 
       return result.toString();
    }
}
