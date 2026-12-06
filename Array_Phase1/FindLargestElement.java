package Array_Phase1;

//Given an integer array, find and return the largest element.
//Input:  [10, 25, 8, 45, 32]
//Output: 45

//Input:  [-10, -5, -20, -2]
//Output: -2

public class FindLargestElement {

    public static int findLargest(int[] arr){
        int max= Integer.MIN_VALUE;
        for(int num: arr){
            if(num > max)
                max = num;
        }
        return max;
    }

    public static void main(String[] args) {
        int arr[] ={1,2,3,4,5,6,7};
        System.out.println( findLargest(arr));
    }
}

//time complexity is O(n).
//space complexity is O(1).