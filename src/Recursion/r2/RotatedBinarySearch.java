package Recursion.r2;

public class RotatedBinarySearch {
    public static void main(String[] args) {
        int[] arr = {4,5,6,1,2,3};
        System.out.println(search(arr,0,arr.length-1,3));
    }
    static int search(int[] arr,int s, int e,int target){
        if(s>e)
            return -1;
        int mid = s+(e-s)/2;

        if(target==arr[mid])
            return mid;
        //check left side is sorted or not
        if(arr[s]<=arr[mid]) {
            if (target >= arr[s] && target <= arr[mid])
                return search(arr, s, mid - 1, target);
            else
                return search(arr, mid + 1, e, target);
        }
        if(target >= arr[mid] && target <= arr[e])
            return search(arr,mid+1,e,target);
        return search(arr,s,mid-1,target);
    }
}
