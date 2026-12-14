class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int s = 0;
        int max = 0;
        int e = 0;

        while (s < nums.length) {
            int cnt = 0;

            if (nums[s] == 0) {
                s++;
                continue;
            } else {
                cnt++;
                e = s + 1;

                while (e < nums.length && nums[e] == 1) {
                    cnt++;
                    e++;
                }

                s = e;
                if (cnt > max) {
                    max = cnt;
                }
            }
        }

        return max;
    }
}