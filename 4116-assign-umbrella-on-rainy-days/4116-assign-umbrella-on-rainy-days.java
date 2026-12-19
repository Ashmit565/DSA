class Solution {
    public String[] assignUmbrella(int[] rain) {
        String[] result = new String[rain.length];
        int balance = 0;
        for (int day = 0; day < rain.length; day++) {
            if (rain[day] == 0) {
                result[day] = "None";
            } else if (day + 1 < rain.length && rain[day + 1] == 1 && balance <= 0) {
                result[day] = "Alice";
                balance++;
            } else {
                result[day] = "Bob";
                balance--;
            }
        }
        return result;
    }
}