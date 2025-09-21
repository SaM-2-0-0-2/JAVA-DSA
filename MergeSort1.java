public class MergeSort1 {
    public static void main(String[] args) {
        int arr[] = {38,27,43,3,9,82,10};
        display(arr);
        mergeSort(arr, 0, arr.length-1);
        display(arr);   
    }

    public static void display(int[] arr){
        System.out.println("\nArray:");
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i] + " ");
        }
    }

    public static void mergeSort(int arr[], int l, int r){
        if(l<r){
            int m = l + (r-l)/2;
            mergeSort(arr, l, m);
            mergeSort(arr, m+1, r);
            merge(arr, l, m, r);
        }
    }

    public static void merge(int arr[], int l, int m, int r){
        int[] merged = new int[r-l+1];
        int x=l, y=m+1, track=0;
        while(x<=m && y<=r){
            if(arr[x]<=arr[y]){
                merged[track++] = arr[x++];
            } else{
                merged[track++] = arr[y++];
            }
        }

        while(x<=m){
            merged[track++] = arr[x++];
        }
        
        while(y<=r){
            merged[track++] = arr[y++];
        }

        for(int i=0; i<=merged.length-1; i++){
            arr[l+i] = merged[i];
        }
    }
}