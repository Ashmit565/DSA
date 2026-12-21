class Solution {
    public boolean wordPattern(String pattern, String s) {
        String[] words = s.split(" ");
        if (pattern.length() != words.length) return false;
        String[] mapped = new String[26];
        Set<String> used = new HashSet<>();
        for (int i = 0; i < words.length; i++) {
            int ch = pattern.charAt(i) - 'a';
            if (mapped[ch] == null) {
                if (!used.add(words[i])) return false;
                mapped[ch] = words[i];
            } else if (!mapped[ch].equals(words[i])) {
                return false;
            }
        }
        return true;
    }
}