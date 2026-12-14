package Array_Phase1;
import java.util.Arrays;

//Given an array and an integer k, rotate the array to the left by k positions.

//Input:  nums = [1, 2, 3, 4, 5, 6, 7]
//        k = 3
//
//Output: [4, 5, 6, 7, 1, 2, 3]

//Input:  nums = [1, 2, 3, 4, 5]
//        k = 2
//
//Output: [3, 4, 5, 1, 2]

public class RotateArrayByKPlaces {
    private void leftRotate(int[] nums, int k) {

        if (nums == null) {
            throw new IllegalArgumentException("Array cannot be null");
        }
        if (nums.length < 2) {
            return;
        }

        int n = nums.length;
        k = k % n;

        //for right rotation
        reverse(nums, 0, n - 1);
        reverse(nums , 0,k-1);
        reverse(nums,k,n-1);
    }
        private void reverse(int arr[], int start, int end){
        int temp =0;
        while(start<end){
            temp= arr[start] ;
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
        }

    public static void main(String[] args) {

        RotateArrayByKPlaces obj = new RotateArrayByKPlaces();

        int[] nums = {1, 2, 3, 4, 5};

        obj.leftRotate(nums, 2);

        System.out.println(Arrays.toString(nums));
    }


}


//1. Left Rotation
//In left rotation, elements move towards the left, and the elements that go out from the beginning are placed at the end.
//nums = [1, 2, 3, 4, 5]  //   <--Rotate left by 2
//k = 2
//Output: [3, 4, 5, 1, 2]  // The first two elements [1, 2] move to the end.

//2. Right Rotation
//In right rotation, elements move towards the right, and the elements that go out from the end are placed at the beginning.
//nums = [1, 2, 3, 4, 5]   //   --> Rotate right by 2
//k = 2
//Output: [4, 5, 1, 2, 3]  //The last two elements [4, 5] move to the beginning.

//Rotation	Reversal order
//Left by k	First k → Remaining → Entire array
//Right by k	Entire array → First k → Remaining
//
//Both algorithms:
//- Time Complexity: O(n)
//- Auxiliary Space: O(1)

//Why does the reversal algorithm require exactly three reversals to achieve the rotation?
//The reversal algorithm uses three reversals because we need to rearrange two parts of the array
// and also restore the original order within each part.
