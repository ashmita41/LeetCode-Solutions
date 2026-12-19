class Solution {
    public int sumCounts(List<Integer> nums) {
        int ans = 0;
        
        for(int i = 0;  i < nums.size(); i++) {
            // ArrayList<Integer> arr = new ArrayList<>();
            HashSet<Integer> set = new HashSet<>();

            for(int j = i; j < nums.size(); j++) {
                set.add(nums.get(j));
                ans += Math.pow(set.size(), 2);
            }
        }

        return ans;
    }
}