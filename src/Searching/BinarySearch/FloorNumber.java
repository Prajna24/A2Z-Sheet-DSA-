package Searching.BinarySearch;

public class FloorNumber {
    static void main(String[] args) {
        int[] arr = {2,3,5,7,14,19,25};
        System.out.println(findFloor(arr,5));
    }
    static int findFloor(int[] arr, int target){
        int st=0, end= arr.length-1;
        while(st<=end) {
            int mid = st + (end - st) / 2;
            if (target == arr[mid])
                return arr[mid];
            else if (target > arr[mid])
                st = mid + 1;
            else
                end = mid - 1;
        }
        return arr[end];
    }
}
/*
arr = [2,3,5,7,14,19,25]
target = 4
O/P = 3
*/