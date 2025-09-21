public class SwapVarwithoutTemp {
    public static void main(String[] args) {
        int var1=2, var2=4;
        System.out.println("Before swapping, A: " + var1 + " B: " + var2);
        var1 = var1 ^ var2;
        var2 = var1 ^ var2;
        var1 = var1 ^ var2;
        System.out.println("After  swapping, A: " + var1 + " B: " + var2);
    }    
}
