import java.util.Arrays;
public class RemoveElement {
    public static void main(String[] args) {
        int Arr[] = {0,5,2,6,6,8,9,8,7};
        Arrays.sort(Arr);
        int target = 6;
        int nl = Removeelement(Arr, target);
        System.out.println("No. of elements after removal: " + nl);
        for(int i = 0; i<Arr.length; i++){
            if(i<nl)
                System.out.print(Arr[i] + " ");
        }
    }    
    public static int Removeelement(int Arr[], int t){
        int numlength = 0;
        for (int i = 0; i < Arr.length; i++) {
            if(Arr[i]!=t)
                Arr[numlength++] = Arr[i];
        }
        return numlength;
    }
}
