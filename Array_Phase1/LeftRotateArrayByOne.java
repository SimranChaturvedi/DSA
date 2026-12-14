package Array_Phase1;
import java.util.Arrays;

//The first element moves to the last position, and every other element shifts one position to the left.
//Input:  {1, 2, 3, 4, 5}
//Output: {2, 3, 4, 5, 1}

public class LeftRotateArrayByOne {
    public static void leftRotateByOne(int[] nums){
        if (nums == null) {
            throw new IllegalArgumentException("Array cannot be null");
        }

        if (nums.length < 2) {   //nums.length is 0, which is less than 2. So the method returns without doing anything.
            return;
        }
        int temp = nums[0];
        for(int i=1;i<nums.length;i++){
            nums[i-1]=nums[i];
        }
        nums[nums.length-1]= temp;
    }

    public static void main(String[] args) {
        int nums[] ={1, 2, 3, 4, 5};
        leftRotateByOne(nums);
        System.out.println(Arrays.toString(nums));
    }
}

//Time complexity- O(n).
//Space Complexity - O(1).