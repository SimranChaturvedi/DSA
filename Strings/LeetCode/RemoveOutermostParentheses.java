package Strings.LeetCode;

//Leetcode Problem-1021

public class RemoveOutermostParentheses {

    public String removeOuterParentheses(String s) {
        StringBuilder result = new StringBuilder();
        int opencount = 0;

        for (char c : s.toCharArray()) {
            if (c == '(') {
                if (opencount > 0) {
                    result.append(c);
                }
                opencount++;
            } else {
                opencount--;
                if (opencount > 0) {
                    result.append(c);
                }
            }
        }
        return result.toString();
    }

    public static void main(String[] args) {
        String s = "(()())(())";
        RemoveOutermostParentheses obj = new RemoveOutermostParentheses();
        String str = obj.removeOuterParentheses(s);
        System.out.println(str);
    }
}
