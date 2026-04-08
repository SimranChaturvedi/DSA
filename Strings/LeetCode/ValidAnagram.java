package Strings.LeetCode;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

//Input: s = "anagram", t = "nagaram"
//Output: true

public class ValidAnagram {

    public static boolean anagram(String s, String t) {
        char ch1[] = s.toCharArray();
        char ch2[] = t.toCharArray();

        Arrays.sort(ch1);
        Arrays.sort(ch2);

        return Arrays.equals(ch1, ch2);
    }

    public static boolean optimized1Anangran(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }
        Map<Character, Integer> map = new HashMap<>();
        // count characters of s and place it in map
        for (char c : s.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        // reduce elements of t after comparing it to s
        for (char c : t.toCharArray()) {
            if (!map.containsKey(c))
                return false;
            map.put(c, map.get(c) - 1); // If elements are present in charArray reduce its count by 1

            if (map.get(c) == 0) {
                map.remove(c);
            }
        }
        return map.isEmpty();  //If empty → returns true  If not empty → returns false
    }

    public static void main(String[] args) {
        String s = "anagram";
        String t = "nagaram";

        // System.out.println(anagram(s, t));
        System.out.println(optimized1Anangran(s, t));
        
    }
}

// Time Complexity - Convert String to Char Array O(n)
// - O(n log n) for sorting arrays since 2 arrays then --> O(n log n) + O(n log
// n) = O(n log n) (ignore constants)
// Compare Arrays - Arrays.equals(ch1, ch2) --> O(n)
// Final Time Complexity - O(n log n)

// Space Complexity - O(n) since we are creating 2 char Arrays.

// "Can we optimize further?"
// Yes — use frequency array / hashmap  soln in optimized1Anangran
//TC and SC for optimized1Anangran is O(n).

// "Can we optimize further?"
// yes, provided all characters are in lower case we can use Arrays
//