import java.util.Stack;
public class ValidParenthesis {
    public static void main(String[] args) {
        String S = "{[()]}";
        boolean x = CheckValidParenthesis(S);
        System.out.println(S +" --> " + x);
        S = "{[(]}";
        x = CheckValidParenthesis(S);
        System.out.println(S +" --> " + x);
    }
    public static boolean CheckValidParenthesis(String s){
        Stack<Character> st =  new Stack<>();
        for (int i=0; i<s.length(); i++){
            if(s.charAt(i)=='{' || s.charAt(i)=='[' || s.charAt(i)=='('){
                st.push(s.charAt(i));
            } else {
                if(!st.empty() && 
                    ((st.peek() == '{' && s.charAt(i) == '}') ||
                     (st.peek() == '[' && s.charAt(i) == ']') ||
                     (st.peek() == '(' && s.charAt(i) == ')'))){
                        st.pop();
                }  else {
                    return false;
                }
            }
        }
        return st.empty();
    }
}
