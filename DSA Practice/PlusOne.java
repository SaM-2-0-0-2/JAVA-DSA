import java.util.Arrays;
public class PlusOne{
    public static void main(String[] args){
        int Input[][] = {{1,2,3},{9,9,9},{6,8,9}};
        for(int i=0; i<Input.length; i++){
            System.out.println("\nOriginal Array: " + Arrays.toString(Input[i]));
            System.out.println("Array after Operation: " + Arrays.toString(plusone(Input[i])));
        }
    }
    public static int[] plusone(int digits[]){
        for(int i=digits.length-1; i>=0; i--) {
            if(digits[i]!=9){
                digits[i] = digits[i] + 1;
                return digits;
            } else {
                digits[i] = 0; 
            }               
        }
        digits = new int[digits.length+1];
        digits[0] = 1;
        return digits;
    }
}