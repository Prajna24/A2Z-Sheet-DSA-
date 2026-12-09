package Searching.BinarySearch;

public class CeilingNumber {
    static void main(String[] args) {
        int[] arr = {2,3,5,7,14,19,25};
        System.out.println(findCeiling(arr,15));
    }
    private static int findCeiling(int[] arr, int target){
        int st=0, end= arr.length-1;
        while(st<=end){
            int mid=st+(end-st)/2;
            if(arr[mid]==target)
                return mid;
            else if(target > arr[mid])
                st=mid+1;
            else
                end=mid-1;
        }
        return st;
    }
}
/*
arr = [2,3,5,7,14,19,25]
target = 15
O/P = 19
*/