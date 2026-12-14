
package Array_Phase1;

import java.util.Arrays;

public class IntersectionOfTwoArrayBruteForce {

    public int[] intersectionArray(int[] arr1, int[] arr2) {

        int[] ans = new int[Math.min(arr1.length, arr2.length)];
        int[] visited = new int[arr2.length];

        int k = 0;

        for (int i = 0; i < arr1.length; i++) {

            for (int j = 0; j < arr2.length; j++) {

                if (arr1[i] == arr2[j] && visited[j] == 0) {

                    ans[k] = arr1[i];
                    k++;

                    visited[j] = 1;
                    break;
                }

                // Both arrays are sorted
                if (arr2[j] > arr1[i]) {
                    break;
                }
            }
        }

        //This is needed because the result array may contain unused positions.
        //It creates a new array containing only the first k elements.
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

//Time Complexity: \(O(n \times m)\) worst case.
//Auxiliary Space: \(O(m)\) for the visited array.
//Output Space: \(O(\min(n,m))\) for the result array.