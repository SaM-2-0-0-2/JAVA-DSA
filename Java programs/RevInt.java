public class RevInt {
    public static void main(String[] args) {
         int a = -200124561;
         System.out.println("Reversed Integer: " + ReverseInteger(a));
    }
 
    public static int ReverseInteger(int x){
         long rev =0;
         while(x!=0){
             rev = rev * 10 + x % 10;
             x = x / 10;
         }
         if(rev>Integer.MAX_VALUE || rev<Integer.MIN_VALUE){
             System.out.println("Value out of range during reversal operation");
             return 0;
         } else{ 
             return (int) rev;
         }
    }
 }
 