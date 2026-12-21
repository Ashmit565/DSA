class Solution {
    public String addStrings(String num1, String num2) {
        StringBuilder sum = new StringBuilder();
        int i = num1.length() - 1, j = num2.length() - 1;
        int carry = 0;
        while (i >= 0 || j >= 0 || carry != 0) {
            int current = carry;
            if (i >= 0) current += num1.charAt(i--) - '0';
            if (j >= 0) current += num2.charAt(j--) - '0';
            sum.append(current % 10);
            carry = current / 10;
        }
        return sum.reverse().toString();
    }
}