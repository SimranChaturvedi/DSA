package Array_Phase1;

//Objective: Determine whether an array is sorted in ascending order.

public class ArrayIsSorted {
    public static boolean isSorted(int[] arr){
        if (arr == null) {
            throw new IllegalArgumentException("Array cannot be null");
        }
        for(int i=0;i<arr.length-1;i++){
            if(arr[i]>arr[i+1]){
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        int arr[] = {5};
        if(isSorted(arr)){
            System.out.println("Array is Sorted");
        }
        else{
            System.out.println("Array is not sorted");
        }
    }
}

//Requirements:
//- Don't use sorting methods.
//- Handle duplicate elements.
//- Handle empty and single-element arrays.
//- Check ascending order.

//    Target complexity:
//        - Time: O(n)
//        - Auxiliary space: O(1)


//For descending order, change it to:
//if (arr[i] < arr[i + 1]) {
//    return false;
//}