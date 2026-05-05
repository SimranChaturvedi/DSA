package Arrays.LeetCode;

//Input: nums = [2,7,11,15], target = 9
// Output: [0,1]
// Explanation: Because nums[0] + nums[1] == 9, we return [0, 1].

public class TwoSum {
    // Brute - Force
    public int[] twoSum(int[] nums, int target) {
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] + nums[j] == target) {
                    return new int[] { i, j };
                }
            }
        }
        return new int[] {};
    }

    //Optimized

    public static void main(String args[]) {
        int nums[] = { 2, 7, 11, 15 };
        int target = 9;
        TwoSum obj = new TwoSum();
        int[] result = obj.twoSum(nums, target);
        System.out.println("[" + result[0] + " " + result[1] + "]");

    }
}


//T.C for brute force- O(n2).
//Even though we return an array, its size is constant (2), so space complexity is O(1). It does not grow with input size.

//Does this affect space complexity?
// 👉 No — it is still O(1)

//  Why?
// The returned array is of fixed size (2 elements)
// Its size does NOT depend on input size n
// Space complexity only considers extra space that grows with input

// Key Rule (Very Important)
// If extra memory is constant (like size 2, 3, 10) → it's O(1)
// If extra memory grows with input (like HashMap storing n elements) → it's O(n)