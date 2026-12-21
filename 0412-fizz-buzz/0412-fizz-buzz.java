class Solution {
    public List<String> fizzBuzz(int n) {
        List<String> result = new ArrayList<>(n);
        for (int num = 1; num <= n; num++) {
            String value = "";
            if (num % 3 == 0) value += "Fizz";
            if (num % 5 == 0) value += "Buzz";
            result.add(value.isEmpty() ? String.valueOf(num) : value);
        }
        return result;
    }
}