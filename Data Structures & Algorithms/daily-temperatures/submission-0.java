class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int[] result = new int[temperatures.length];
        for (int i = 0; i < temperatures.length; i++) {
            int max = temperatures[i];
            int index = 0;
            for (int j = i + 1; j < temperatures.length; j++) {
                int right = temperatures[j];
                int left = temperatures[i];
                if (right > left) {
                    if (right > max) {
                        max = right;
                        index = j - i;
                        break;
                    }
                }
            }
            if (max == temperatures[i]) {
                result[i] = 0;
            } else {
                result[i] = index;
            }
        }
        return result;
    }
}
