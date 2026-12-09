package Array_Phase1;

//Given an integer array and a target value, find the index of the target. If the target doesn't exist, return -1.
//Input:  nums = [10, 20, 30, 40, 50]
//Target: 30
//
//Output: 2

//Input:  nums = [10, 20, 30, 40, 50]
//Target: 100
//
//Output: -1


import java.util.Arrays;

public class LinearSearch {
    public static int linearSearch(int[] nums, int target) {
        for (int i = 0; i < nums.length; i++) {
         if(nums[i]== target){
             return i;
         }
        }
        return -1;
    }

    public static void main(String[] args) {
        int arr[]= {10, 20, 30, 20, 40};
        System.out.println( linearSearch(arr,20));
    }
}


//1. Start traversing from index 0.
//2. Compare each element with the target.
//3. If a match is found, return its index immediately.
//4. If the loop finishes without finding it, return -1.
//Complexity expected
//Case	Time complexity
//Best case (first element matches)	O(1)
//Average case	O(n)
//Worst case (last element or absent)	O(n)
//- Time: O(n) worst case.
//- Auxiliary Space: O(1).