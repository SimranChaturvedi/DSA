package Array_Phase1;

//Objective: Remove duplicate elements from a sorted array in place and return the number of unique elements.

//Input:  {1, 1, 2, 2, 3, 4, 4, 5}
//
//Output: [1, 2, 3, 4, 5, 4, 4, 5]
//Unique elements count = 5

import java.util.Arrays;

public class RemoveDuplicateFromSortedArray {

    public static int removeDuplicates(int[] arr){
        if (arr == null) {
            throw new IllegalArgumentException("Array cannot be null");
        }
        if (arr.length == 0) {
            return 0;
        }
        int i=0;
        for(int j=1;j<arr.length;j++){
            if(arr[j]!= arr[i]){
                arr[i+1]=arr[j];
                i++;
            }
        }
            return i+1;
    }

    public static void main(String[] args) {
        int arr[] = {1, 1, 2, 2, 3, 4, 4, 5};
        removeDuplicates(arr);
        System.out.println(Arrays.toString(arr));
    }
}

//Important requirements
//1. The input array is already sorted.
//2. Don't create another array.
//3. Don't use a HashSet or other collection.
//4. Modify the original array.
//5. Return the number of unique elements.
//Complexity target
//- Time: O(n)
//- Auxiliary space: O(1)

//Understand the two-pointer approach
//We'll use two pointers:
//- i — tracks the position of the last unique element.
//- j — scans the array to find the next unique element.
//Initially:
//- i = 0
//- j = 1
//Compare arr[i] and arr[j].
//- If they are equal, skip the duplicate and move j.
//- If they are different, increment i and place the new unique element at arr[i].
//Continue until the array is traversed.

//Remember the Brute-force approach is using Set.

//5. Important interview questions
//Q1. Why do we return i + 1 instead of i?
//
//Because i represents an index, and the number of unique elements is the index plus one.
//
//Q2. Why does this algorithm work only for sorted arrays?
//
//Because duplicates are adjacent in a sorted array. We can identify them by comparing the current element with the last unique element.
//
//Q3. Can we solve this using HashSet?
//
//Yes, but that requires O(n) additional space. The two-pointer solution achieves O(1) auxiliary space.