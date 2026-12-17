class Solution {
    public String reversePrefix(String s, int k) {
        StringBuilder prefix = new StringBuilder(s.substring(0, k));
        return prefix.reverse().append(s.substring(k)).toString();
    }
}