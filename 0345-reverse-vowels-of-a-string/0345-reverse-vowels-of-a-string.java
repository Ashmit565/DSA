class Solution {
    public String reverseVowels(String s) {
        char[] letters = s.toCharArray();
        String vowels = "aeiouAEIOU";
        int left = 0, right = letters.length - 1;
        while (left < right) {
            if (vowels.indexOf(letters[left]) < 0) {
                left++;
            } else if (vowels.indexOf(letters[right]) < 0) {
                right--;
            } else {
                char temp = letters[left];
                letters[left++] = letters[right];
                letters[right--] = temp;
            }
        }
        return new String(letters);
    }
}