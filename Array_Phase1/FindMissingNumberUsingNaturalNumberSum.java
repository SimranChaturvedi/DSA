package Array_Phase1;

//You are given an array containing n distinct numbers taken from the range [0, n].
//Find the one number that is missing from the array.

//Input:  nums = [3, 0, 1]
//Output: 2
//Input:  nums = [9,6,4,2,3,5,7,0,1]
//Output: 8

public class FindMissingNumberUsingNaturalNumberSum {
    public static int missingNumber(int[] nums) {
        int  n= nums.length;
        int sum=0;
        int naturalnoSum= n*(n+1)/2;
        for(int i=0;i<n;i++){
            sum = sum+nums[i];
        }
        return naturalnoSum-sum;

    }

    public static void main(String[] args) {
        int num[]= {9,6,4,2,3,5,7,0,1};
        System.out.println(missingNumber(num));
    }
}

//Expected complexity: O(n) time and O(1) auxiliary space.