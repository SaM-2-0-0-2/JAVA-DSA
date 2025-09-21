public class RomanToInt {
    public static void main(String[] args) {
        String s = "MCDL";  
        System.out.println(s + " -> " + RomanToInteger(s));
    }

    public static int RomanToInteger(String S){
        int num = 0;
        for (int i=S.length()-1;i>=0;i--){
            switch (S.charAt(i)) {
                case 'M': 
                    num = num + 1000;
                    break;
                case 'D':
                    num = num + 500;
                    break;
                case 'C':
                    if(num>=500) num = num - 100;   //CM   CD
                    else num = num + 100;
                    break;
                case 'L':
                    num = num + 50;
                    break;
                case 'X':
                    if(num>=50) num = num - 10;
                    else num = num + 10;
                    break;
                case 'V':
                    num = num + 5;
                    break;
                case 'I':
                    if(num>=5) num = num - 1;
                    else num = num + 1;
                    break;
                default:
                    num = -1; i = 0;
                    System.out.println("Invalid Roman Character");
                    break;
            }
        }
        return num;
    }
}
