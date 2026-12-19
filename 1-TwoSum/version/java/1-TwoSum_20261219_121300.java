// Last updated: 19/12/2026, 12:13:00
1class Solution {
2    public int[] twoSum(int[] nums, int target) {
3     
4
5        HashMap<Integer, Integer> map = new HashMap<>();
6
7        for (int i = 0; i < nums.length; i++) {
8
9            int complement = target - nums[i];
10
11            if (map.containsKey(complement)) {
12                return new int[]{map.get(complement), i};
13            }
14
15            map.put(nums[i], i);
16        }
17
18        return new int[]{};
19    }
20}
21
22