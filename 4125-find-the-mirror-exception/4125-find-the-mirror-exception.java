class Solution {
    public int findMirrorException(int[] nums) {
        boolean[] present = new boolean[101];
        for (int value : nums) present[value] = true;
        for (int value : nums) {
            int remaining = value;
            int reversed = 0;
            while (remaining > 0) {
                reversed = reversed * 10 + remaining % 10;
                remaining /= 10;
            }
            if (reversed >= present.length || !present[reversed]) return value;
        }
        return -1;
    }
}