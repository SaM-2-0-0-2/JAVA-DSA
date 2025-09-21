public class ReverseSignedInteger {
    public static void main(String[] args) {
        int a = 214748364;
        System.out.println("Reversed form of " + a + ": " + RevSignInt(a));
    }
    public static int RevSignInt(int a){
        long res = 0;
        while(a>0){
            res = res*10 + a%10;
            a = a/10;
        }
        if(res<Integer.MIN_VALUE || res> Integer.MAX_VALUE){
            System.out.println("Overflow Occured"); 
            return 0;
        }
        return (int) res;
    }    
}
