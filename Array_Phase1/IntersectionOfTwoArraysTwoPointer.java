package Array_Phase1;

import java.util.Arrays;

public class IntersectionOfTwoArraysTwoPointer {
    public int[] intersectionArray(int[] arr1, int[] arr2) {
        int[] ans = new int[Math.min(arr1.length, arr2.length)];
        int i = 0;
        int j = 0;
        int k = 0;

        while (i < arr1.length && j < arr2.length) {
            if (arr1[i] < arr2[j]) {
                i++;
            } else if (arr1[i] > arr2[j]) {
                j++;
            } else {
                ans[k] = arr1[i];
                k++;
                i++;
                j++;

            }
        }
        return Arrays.copyOf(ans, k);
    }
    public static void main(String[] args) {

        IntersectionOfTwoArrayBruteForce obj = new IntersectionOfTwoArrayBruteForce();

        int[] arr1 = {1, 2, 2, 3, 4, 5};
        int[] arr2 = {2, 2, 3, 5, 6};

        int[] result = obj.intersectionArray(arr1, arr2);

        System.out.println("Intersection: " + Arrays.toString(result));
    }
}

//Complexity	Value
//Time	\(O(n+m)\)
//Auxiliary space	\(O(1)\)
//Output space	\(O(\min(n,m))\)


