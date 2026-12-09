package Array_Phase1;

public class FindMissingNumberUsingXOROperator {
    public static int missingNumber(int[] nums) {
        int xor = nums.length;

        for (int i = 0; i < nums.length; i++) {
            xor = xor ^ i ^ nums[i];
        }

        return xor;
    }

    public static void main(String[] args) {
        int num[]= {1,2,4};
        System.out.println(missingNumber(num));

    }
}

//1. What is XOR (^)?
//XOR stands for Exclusive OR.
//
//It compares two bits and returns:
//- 1 if both bits are different.
//- 0 if both bits are the same.

//Property 1: Number XOR itself is zero  --> 5 ^ 5 = 0
//Number XOR zero is the number itself   --> 5 ^ 0 = 5
//Property 3: XOR is commutative and associative --> a^b = b^a

