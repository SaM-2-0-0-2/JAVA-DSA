import java.util.Arrays;

public class MergeSort {
    public static void main(String[] args) {
        int Arr[] = {9,6,2,3,5,8};
        System.out.println("Original Array: " + Arrays.toString(Arr));
        Mergesort(Arr,0,Arr.length-1);
        System.out.println("Sorted Array: " + Arrays.toString(Arr));    
    }

    public static void Mergesort(int[] Arr, int l, int r) {
        if(l<r){
            int mid = l + (r-l)/2; //(l+r)/2
            Mergesort(Arr, l, mid);
            Mergesort(Arr, mid+1, r);
            Merge(Arr,l,mid,r);
        }
    }

    public static void Merge(int[] Arr, int l, int m, int r){
        int[] Merged = new int[r-l+1];
        int track = 0, i = l, j = m+1;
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
        for (i = 0; i < Merged.length; i++) {
            Arr[l+i] = Merged[i];
        }
    }
}
