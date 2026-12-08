package Array_Phase1;

//Problem statement: Given an integer array, find and return the smallest element.
//Input:  [10, 25, 8, 45, 32]
//Output: 8

//Input:  [-10, -5, -20, -2]
//Output: -20

public class FindSmallestElement {

    public static int findSmallest(int[] arr){
        if (arr == null || arr.length == 0) {
            throw new IllegalArgumentException("Array cannot be null or empty");
        }

        int smallest = Integer.MAX_VALUE;

        for(int num : arr){
            if (num < smallest)
                smallest = num ;
        }
        return smallest;
    }

    public static void main(String[] args) {
        // to demonstrate null version
//        int[] arr = null;
//        int[] arr = {}; -> indicate empty array
        int arr[]= {1,2,3,4,6,7};
        System.out.println(findSmallest(arr));
    }
}

//Time Complexity  -> O(n)
//Space Complexity -> O(1)
//Important interview point: Always check arr == null before accessing arr.length, otherwise you'll get a NullPointerException.

//null	No array object is referenced
//{}	Array exists, but contains zero elements

//Both are different situations, even though we handle them using the same exception type.