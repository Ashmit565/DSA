class Solution {
    public char findTheDifference(String s, String t) {
        int extra = 0;
        for (int i = 0; i < s.length(); i++) {
            extra += t.charAt(i) - s.charAt(i);
        }
        extra += t.charAt(t.length() - 1);
        return (char) extra;
    }
}