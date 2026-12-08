package Array_Phase1;

//Input: nums = [3,2,2,3], val = 3
//Output: 2, nums = [2,2,_,_]

//Input: nums = [0,1,2,2,3,0,4,2], val = 2
//Output: 5, nums = [0,1,4,0,3,_,_,_]

import java.util.Arrays;

public class LeetCode_27RemoveElement {
    public static int removeElement(int[] nums, int val) {
        int i=0;
        for(int j=0; j<nums.length;j++){
            if(nums[j]!= val){
                nums[i] = nums[j];
                i++;
            }
        }
        return i;
    }

    public static void main(String[] args) {
        int num[] = {2, 2, 2, 2};
        removeElement(num,2);
        System.out.println(Arrays.toString(num));
    }

}

//2. Two-pointer approach
//We'll use two pointers:
//- i → tracks the position where the next valid element should be placed.
//- j → traverses the entire array.
//Logic:
//1. Traverse the array using j.
//2. If arr[j] != val, copy it to arr[i].
//3. Increment i.
//4. If arr[j] == val, skip it.
//5. Return i as the number of remaining elements.

//Requirements:
//- Modify the original array.
//- Don't create another array.
//- Don't use collections.
//- Return the number of elements not equal to val.
//Expected complexity:
//- Time: O(n)
//- Auxiliary space: O(1)