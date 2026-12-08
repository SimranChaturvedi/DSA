package Array_Phase1;

// Problem statement: Given an integer array, find the second largest distinct element.
//        Example 1:
//        Input:  [10, 20, 5, 8, 30]
//        Output: 20
//
//
//        Example 2:
//        Input:  [10, 10, 8, 8, 5]
//        Output: 8
//
//
//        Example 3:
//        Input:  [10, 10, 10]
//        Output: No second largest element

public class SecondLargest {
    public static int findSecondLargest(int[] arr) {
        if (arr == null || arr.length < 2) {
            throw new IllegalArgumentException(" Array must contain more than 2 elemnts");
        }
        int largest = arr[0];
        int secondLargest = Integer.MIN_VALUE;
        boolean foundSecondLargest = false;

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > largest) {
                secondLargest = largest;
                largest = arr[i];
                foundSecondLargest = true;
            }
            else if (arr[i] < largest &&
                    (!foundSecondLargest || arr[i] > secondLargest)) {
                secondLargest = arr[i];
                foundSecondLargest = true;
            }
        }
        if (!foundSecondLargest) {
            throw new IllegalArgumentException("Second Largest not exists");
        }
        return secondLargest;
    }

    public static void main(String[] args) {
        int arr[]= {Integer.MIN_VALUE, 5};
        System.out.println(findSecondLargest(arr));
    }
}

//Interview constraints
//Try to achieve:
//Metric	Expected
//Time complexity	O(n)
//Auxiliary space	O(1)
//Traversals	Single traversal
//Sorting	Not allowed

//Important interview takeaway: Never use Integer.MIN_VALUE alone as a marker for "not found"
// when it is also a valid array element. That's exactly why we introduced foundSecondLargest.