import java.util.Arrays;
public class secondsmallest {
    public static void main(String[] args) {
        int arr[] = {5,6,9,72,8,5,2,0,1,45};
        System.out.println("Arrays: " + Arrays.toString(arr));
        System.out.println("Smallest and Second Smallest: " +  Arrays.toString(Find2ndSmall(arr)));
    }
    public static int[] Find2ndSmall(int[] arr){
        if(arr.length<2) return null;
        int firstmin = Integer.MAX_VALUE, secondmin = Integer.MAX_VALUE;
        if(arr.length==2){
            if(arr[1]<arr[0]) return new int[]{arr[1],arr[0]};
            else return new int[]{arr[0], arr[1]};
        }
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]<firstmin){
                secondmin = firstmin;
                firstmin = arr[i];
            } else if( arr[i]<secondmin){
                secondmin = arr[i];
            }
        }
        return new int[]{firstmin,secondmin};
    }
}
