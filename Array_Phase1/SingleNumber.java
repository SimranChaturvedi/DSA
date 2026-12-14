package Array_Phase1;

//Given a non-empty integer array, every element appears exactly twice except for one element,
// which appears only once. Find that single element.
//Input:  [2, 2, 1]
//Output: 1

//Input:  [4, 1, 2, 1, 2]
//Output: 4

import java.util.Arrays;

public class SingleNumber {
    public static int singleNumber(int[] nums){
        int xor = 0;

        for(int i=0;i<nums.length;i++){
            xor= xor ^ nums[i];
        }
        return xor;
    }

    public static void main(String[] args) {
        int[] nums = {4, 1, 2, 1, 2};

        System.out.println(singleNumber(nums));
    }
    }



//Try solving it using the XOR concept we just learned.
//
//Hint: Every duplicate number cancels itself out.
//Parameter	Complexity
//Time	O(n)
//Auxiliary Space	O(1)