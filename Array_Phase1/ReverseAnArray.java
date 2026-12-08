package Array_Phase1;
import java.util.Arrays;

//Objective: Reverse the elements of an array in place, without using another array.
//Input:  {10, 20, 30, 40, 50}
//Output: {50, 40, 30, 20, 10}


public class ReverseAnArray {
    public static void reverseArray(int[] arr){
        if (arr == null) {
            throw new IllegalArgumentException("Array cannot be null");
        }

        int left = 0;
        int right =arr.length-1;
        int temp;
        while(left<right){

             temp = arr[left];
            arr[left]= arr[right];
            arr[right]=temp;
            left++;
            right --;
        }
    }

    public static void main(String[] args) {
        int arr[]= {10, 20, 30, 40, 50};
        System.out.println("Array before reversing");
        System.out.println(Arrays.toString(arr));
        System.out.println("Array after reversing");
        reverseArray(arr);
        System.out.println(Arrays.toString(arr));
    }
}

//Requirements
//1. Don't use another array.
//2. Don't use built-in reverse methods.
//3. Modify the original array.
//4. Handle empty arrays, single elements and duplicate values.

//Expected complexity:
//- Time: O(n) We visit approximately n/2 elements
//- Auxiliary space: O(1) Only three variables; no extra array

//Interview follow-ups
//        1. Do we modify the original array?
//        Yes. We perform swapping directly on the original array. We don't create another array.
//        This is called in-place modification.
//        2. Why left < right instead of left <= right?
//        Exactly! When both pointers reach the middle element (for an odd-length array), there is no need to swap it with itself.