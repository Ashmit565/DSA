class Solution {
    public int romanToInt(String s) {
        int total = 0;
        int rightValue = 0;
        for (int i = s.length() - 1; i >= 0; i--) {
            int value = switch (s.charAt(i)) {
                case 'I' -> 1;
                case 'V' -> 5;
                case 'X' -> 10;
                case 'L' -> 50;
                case 'C' -> 100;
                case 'D' -> 500;
                default -> 1000;
            };
            total += value < rightValue ? -value : value;
            rightValue = value;
        }
        return total;
    }
}