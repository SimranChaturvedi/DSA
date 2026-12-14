package Array_Phase1;

import java.util.Arrays;

//arr1 = [1, 2, 2, 3, 4, 5]
//arr2 = [2, 2, 3, 5, 6]
//Output = [2, 3, 5]

public class UniqueIntersection {
    public int[] intersectionUnique(int[] arr1, int[] arr2){
        int ans[]= new int[Math.min(arr1.length, arr2.length)];
        int i=0; int j=0; int k=0;

        while (i < arr1.length && j < arr2.length) {
            if (arr1[i] < arr2[j]) {
                i++;
            } else if (arr1[i] > arr2[j]) {
                j++;
            } else {
                if (k == 0 || ans[k - 1] != arr1[i]) {
                    ans[k] = arr1[i];
                    k++;
                }
                i++;
                j++;
            }
        }
        return Arrays.copyOf(ans,k);
    }
    public static void main(String[] args) {

        UniqueIntersection obj = new UniqueIntersection();

        int[] arr1 = {1, 2, 2, 3, 4, 5};
        int[] arr2 = {2, 2, 3, 5, 6};

        int[] result = obj.intersectionUnique(arr1, arr2);

        System.out.println("Intersection: " + Arrays.toString(result));
    }
}

//Condition	Pointer movement
//arr1[i] < arr2[j]	i++
//arr1[i] > arr2[j]	j++
//arr1[i] == arr2[j]	i++ and j++

//Complexity:
//- Time: O(n + m)
//- Auxiliary space: O(1)
//- Output space: O(min(n, m))