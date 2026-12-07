class Solution {
    public int[] twoSum(int[] nums, int target) {
        int check = 0;
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int idx = 0; idx <= nums.length - 1; idx++) {
            if (!map.containsKey(nums)) {
                map.put(nums[idx], idx);
            }
        }
        for (int idx = 0; idx <= nums.length - 1; idx++) {
            check = target - nums[idx];

            if (map.containsKey(check) && map.get(check) != idx) {
                return new int[] {idx, map.get(check)};
            }
        }
        return new int[] {};
    }
}