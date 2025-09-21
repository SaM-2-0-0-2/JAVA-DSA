import java.util.Arrays;
public class MergeSort{
    public static void main(String[] args) {
        int Arr[] = {9,6,8,2,4,7,2,3,4,5,0,1};
        System.out.println("Original Array: " + Arrays.toString(Arr));
        Mergesort(Arr,0, Arr.length-1);
        System.out.println("Sorted Array: " + Arrays.toString(Arr));
    }
    
    public static void Mergesort(int[] Arr, int l, int r){
        if(l<r){
            int mid = l+(r-l)/2;  
            Mergesort(Arr, l, mid);
            Mergesort(Arr, mid+1, r);
            Merge(Arr, l, mid, r);
        }
    }

    public static void Merge(int[] Arr, int l, int m, int r){
        int[] Merged = new int[r-l+1];
        int i=l, j=m+1, track=0;
        
        while(i<=m && j<=r){
            if(Arr[i]<=Arr[j]){
                Merged[track++] = Arr[i++];
            } else {
                Merged[track++] = Arr[j++];
            }
        }

        while(i<=m){
            Merged[track++] = Arr[i++];
        }

        while(j<=r){
            Merged[track++] = Arr[j++];
        }
                                                  //----------Alternative Approach----------              
        for(i=0, j=l; i<Merged.length; i++, j++){ // for(i=0; i<Merged.length; i++){
            Arr[j] = Merged[i];                       // Arr[l+i] = Merged[i]; //to ignore j
        }                                         // }
    }
}