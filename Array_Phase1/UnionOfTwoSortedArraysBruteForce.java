package Array_Phase1;
import java.util.Arrays;

//Brute force solution using Set

import java.util.Set;
import java.util.TreeSet;

public class UnionOfTwoSortedArraysBruteForce {
    public int [] unionArray(int[] nums1, int[]nums2){
        Set<Integer> unionSet =new TreeSet<>();
        for(int num: nums1){
            unionSet.add(num);    //  O(nlogn)
        }
        for(int num: nums2){
            unionSet.add(num);    // n2(logn) n-size of set which varies
        }

        //convert set to an Array
        int[] result= new int[unionSet.size()];
        int i=0;
        for(int num: unionSet){
            result[i++] = num;     //O(n1+n2)
        }
        return result;
    }

    public static void main(String[] args) {

        UnionOfTwoSortedArraysBruteForce obj =
                new UnionOfTwoSortedArraysBruteForce();

        int[] nums1 = {1, 2, 2, 3, 4};
        int[] nums2 = {2, 3, 5, 6};

        int[] result = obj.unionArray(nums1, nums2);

        System.out.println(Arrays.toString(result));
    }
}
//T.C- =O(n1logn + n2logn) + O(n1+n2)
//     - O(nlogn) + O(log(m+n)) + O(n+m)
//     =O((n+m)log(n+m))

//S.C-  = O(n1+n2) + O(n1+n2)
//                    |
//                   required to return the answer.
//S.C- O(n+m) due to TreeSet and resultArray