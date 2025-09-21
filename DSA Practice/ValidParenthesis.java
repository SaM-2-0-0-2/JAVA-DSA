import java.util.Stack;
public class ValidParenthesis {
    
    public static void main(String[] args) {
        String Input[] = {"{{[]}}","{(])}"};
        for (int i = 0; i < Input.length; i++) {
            System.out.println(Input[i] + " --> " + IsValid(Input[i]));
        }
    }
    
    public static boolean IsValid(String S){
        Stack<Character> St = new Stack<>();
        
        for (int i = 0; i < S.length(); i++) {
            if(S.charAt(i)=='{' || S.charAt(i)=='[' || S.charAt(i)=='('){
                St.push(S.charAt(i));
            } else {
                if(!St.empty() && ((St.peek()=='{' && S.charAt(i)=='}') ||
                                   (St.peek()=='[' && S.charAt(i)==']') ||
                                   (St.peek()=='(' && S.charAt(i)==')'))){
                        St.pop();
                } else {
                    return false;
                }
            }
        }
        return St.empty();
    }
}
