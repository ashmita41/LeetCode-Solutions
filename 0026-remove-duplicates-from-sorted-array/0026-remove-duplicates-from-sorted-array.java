class Solution {
    public int removeDuplicates(int[] nums) {
        int checkVal = nums[0];
        int k = 0;

        int i = 1;
        while(i < nums.length) {
            if(nums[i] > checkVal) {
                checkVal = nums[i];
                System.out.println(checkVal);
                nums[++k] = checkVal;
            }
            i++;
        }

        return k+1;
    }
}