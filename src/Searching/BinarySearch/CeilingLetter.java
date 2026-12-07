package Searching.BinarySearch;

public class CeilingLetter {
    static void main(String[] args) {
        char[] arr = {'c','f','j'};
        System.out.println(findCeilingLetter(arr,'c'));
    }
    static char findCeilingLetter(char[] arr, char target){
        int st=0, end=arr.length-1;
        while(st<=end){
            int mid=st+(end-st)/2;
            if(target >= arr[mid])
                st=mid+1;
            else
                end=mid-1;
        }
        return arr[st % arr.length];
    }
}

/*
Example 1:
Input: letters = ["c","f","j"], target = "c"
Output: "f"
Explanation: The smallest character that is lexicographically greater than 'c' in letters is 'f'.

Example 2:
Input: letters = ["x","x","y","y"], target = "z"
Output: "x"
Explanation: There are no characters in letters that is lexicographically greater than 'z' so we return letters[0].
*/