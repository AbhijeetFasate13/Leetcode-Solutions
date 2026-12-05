class Solution {
    public String resultingString(String s) {
        StringBuilder stack = new StringBuilder();

        for (char ch : s.toCharArray()) {

            if (stack.length() > 0 &&
                    (Math.abs(stack.charAt(stack.length() - 1) - ch) == 1
                            || Math.abs(stack.charAt(stack.length() - 1) - ch) == 25)) {

                stack.deleteCharAt(stack.length() - 1);

            } else {
                stack.append(ch);
            }
        }

        return stack.toString();
    }
}