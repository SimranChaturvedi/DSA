package Array_Phase1;

//Given an integer array nums, move all 0s to the end of the array while maintaining the relative order of all non-zero elements.

//Input:  [0, 1, 0, 3, 12]
//Output: [1, 3, 12, 0, 0]

//Input:  [0]
//Output: [0]

import java.util.Arrays;

public class MoveZeroesToEnd {
    public static void moveZeroes(int[] nums) {
        int j=-1;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==0){
                j=i;
                break;
            }
        }
        if(j==-1){
            return;
        }
        for(int i =j+1;i<nums.length;i++){
            if (nums[i]!=0){      //we already got our first 0 element have to swap it with non-zero element.
                int temp = nums[i];
                nums[i]= nums[j];
                nums[j]= temp;
                j++;
            }
        }
    }

    public static void main(String[] args) {
        int nums[] = {0,1,0,3,12};
        moveZeroes(nums);
        System.out.println(Arrays.toString(nums));
    }

}

//Think about the two-pointer technique we just used in Remove Element.
//- One pointer will traverse the entire array.
//- Another pointer will track the position where the next non-zero element should go.
//- Preserve the relative order of non-zero elements.
//- Do not create another array.
//Interview expectations:
//- Time Complexity: O(n)
//- Auxiliary Space Complexity: O(1)


//Understanding your two pointers
//Your approach is worth remembering:
//- j identifies the position of the first zero.
//- i traverses the remaining array to find non-zero elements.
//- When a non-zero element is found, you swap it with the zero at j.
//- Increment j to identify the next position where a non-zero element should go.
//This also preserves the relative order of non-zero elements.


//Test cases
//Input	Expected output	Status
//[0,1,0,3,12]	[1,3,12,0,0]	Pass
//[1,2,3]	[1,2,3]	Pass
//[0,0,1,2,3]	[1,2,3,0,0]	Pass
//[1,2,3,0,0]	[1,2,3,0,0]	Pass
//[0,0,0]	[0,0,0]	Pass

//Why are we using swapping instead of simply assigning nums[j] = nums[i]?
//"We use swapping to move non-zero elements to the earliest available zero position
// without losing the zero. Simple assignment would overwrite the zero,
// whereas swapping preserves it and allows us to maintain the relative order of non-zero elements."

//What would happen to the original zero if we only used assignment?
//The original zero would be overwritten and lost because assignment replaces its value with the non-zero element.
// It would no longer be available to move to the end of the array.