
package Array_Phase1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class UnionOfTwoSortedArrays {

    public int[] findUnion(int[] arr1, int[] arr2) {

        if (arr1 == null || arr2 == null) {
            throw new IllegalArgumentException("Arrays cannot be null");
        }

        int n = arr1.length;
        int m = arr2.length;

        List<Integer> union = new ArrayList<>();

        int i = 0;
        int j = 0;

        // Process both arrays
        while (i < n && j < m) {

            int value;

            if (arr1[i] < arr2[j]) {
                value = arr1[i++];
            }
            else if (arr1[i] > arr2[j]) {
                value = arr2[j++];
            }
            else {     //Handles equal elements across the two arrays
                value = arr1[i];
                i++;
                j++;
            }

            // Avoid duplicates
            if (union.isEmpty() ||
                    union.get(union.size() - 1) != value) {  //union.get(union.size()-1) != value	Prevents duplicates within either array and across both arrays
                union.add(value);
            }
        }

        // Process remaining elements of arr1
        while (i < n) {
            int value = arr1[i++];

            if (union.isEmpty() ||
                    union.get(union.size() - 1) != value) {
                union.add(value);
            }
        }

        // Process remaining elements of arr2
        while (j < m) {
            int value = arr2[j++];

            if (union.isEmpty() ||
                    union.get(union.size() - 1) != value) {
                union.add(value);
            }
        }

        // Convert List to int array
        int[] result = new int[union.size()];

        for (int k = 0; k < union.size(); k++) {
            result[k] = union.get(k);
        }

        return result;
    }

    public static void main(String[] args) {

        UnionOfTwoSortedArrays obj =
                new UnionOfTwoSortedArrays();

        int[] arr1 = {1, 1, 2, 3,5,6};
        int[] arr2 = {2, 2, 3, 4,9};

        int[] result = obj.findUnion(arr1, arr2);

        System.out.println("Union: " + Arrays.toString(result));
    }
}

//- Time: \(O(n+m)\)
//- Auxiliary space: \(O(U)\)
//- Output space: \(O(U)\)
//Here, U is the number of distinct elements in the union.
//
//Important: Both input arrays must be sorted in ascending order for this two-pointer approach to work correctly.