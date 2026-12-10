class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> indexByValue = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            indexByValue.put(nums[i], i);
        }
        for (int[] operation : operations) {
            int oldValue = operation[0];
            int newValue = operation[1];
            int index = indexByValue.get(oldValue);
            nums[index] = newValue;
            indexByValue.remove(oldValue);
            indexByValue.put(newValue, index);
        }
        return nums;
    }
}