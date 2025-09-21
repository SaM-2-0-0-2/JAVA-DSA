
public class ValidAnagram{
    public static void main(String[] args){
        String s1 = "Rats", s2 = "staR";
        System.out.println("Strings \"" + s1 + "\" & \"" + s2 + (IsAnagram(s1,s2)?"\" are anagram strings.":"\" aren't anagram strings."));
    }
    public static boolean IsAnagram(String s, String t){
        int alphabet[] =  new int[52];
        
        for (int i = 0; i < s.length(); i++) {
            alphabet[s.charAt(i)-'A']++;
        }
        for (int i = 0; i < s.length(); i++) {
            alphabet[t.charAt(i)-'A']--;
        }
        for(int i : alphabet){
            if(i!=0)    return false;
        }
        return true;
    }
}