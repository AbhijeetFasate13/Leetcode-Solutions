class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder newS = new StringBuilder();
        int n = words.length;

        for (int i = 0; i < n; i++) {
            newS.append(words[i]);
            if (newS.length() > s.length())
                break;
            if (newS.toString().equals(s))
                return true;
        }
        return false;
    }
}