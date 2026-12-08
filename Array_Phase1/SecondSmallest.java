package Array_Phase1;

//Objective: Find the second-smallest distinct element in an integer array.

//Input:  {10, 5, 20, 8, 5, 30}
//Output: 8


public class SecondSmallest {

    public static int findSecondSmallest(int[] arr){
        if (arr == null || arr.length < 2) {
            throw new IllegalArgumentException("Array length must be increased");
        }
        int smallest = arr[0];
        int secondSmallest = Integer.MAX_VALUE;
        boolean foundSecondSmallest = false;

        for(int i=1;i<arr.length;i++){
            if(arr[i]< smallest){
                secondSmallest=smallest;
                smallest=arr[i];
                foundSecondSmallest= true;
            }
            else if (arr[i] > smallest &&
                    (!foundSecondSmallest || arr[i] < secondSmallest)){
                secondSmallest = arr[i];
                foundSecondSmallest = true;
            }
        }
        if(!foundSecondSmallest){
            throw new IllegalArgumentException("Second Smallest not found");
        }
        return secondSmallest;
    }

    public static void main(String[] args) {
        int arr[] =    {5};
        System.out.println(findSecondSmallest(arr));
    }
}

//    Edge cases to consider-
//        {5, 5, 5, 5}	No second smallest
//        {-10, -20, -30}	-20
//        {Integer.MAX_VALUE, 5}	Integer.MAX_VALUE
//        {5}	Invalid input

//Requirements:
//        1. Don't use sorting.
//        2. Solve in one traversal.
//        3. Handle duplicate values.
//        4. Handle negative numbers and integer boundary values.
//        5. Throw IllegalArgumentException if no second-smallest distinct element exists.
//        Target complexity:
//        - Time: O(n)
//        - Auxiliary space: O(1)