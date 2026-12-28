class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> seen = new HashSet<>();
        boolean hasDup = false;
        for (int num : nums) {
            if (!seen.add(num)) {
                hasDup = true;;
            }
        }
        return hasDup;
    }
}