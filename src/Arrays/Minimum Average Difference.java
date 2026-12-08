class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;

        // Step 1: Calculate the total sum first. 
        // TRAP AVOIDED: We use 'long' to prevent Integer Overflow!
        long totalSum = 0;
        for (int num : nums) {
            totalSum += num;
        }

        long leftSum = 0;
        long rightSum = totalSum;

        // Trackers for our final answer
        int minDiff = Integer.MAX_VALUE; // Start with worst case
        int bestIndex = -1;

        // "We have to return i and have to run a loop i=0 to i=n..."
        for (int i = 0; i < n; i++) {

            // The "Bank Transfer": Move the current number from right to left!
            leftSum += nums[i];
            rightSum -= nums[i];

            // "...and inside that we have to find the average of first i terms..."
            // (i + 1) because index 0 means 1 element, index 1 means 2 elements, etc.
            long leftAvg = leftSum / (i + 1);

            // "...and n-i terms"
            long rightAvg = 0;
            // TRAP AVOIDED: Prevent Divide-By-Zero! 
            // If we are at the very last element (i == n-1), there are 0 elements left on the right!
            if (i != n - 1) {
                rightAvg = rightSum / (n - i - 1);
            }

            // Calculate the absolute difference
            int currentDiff = (int) Math.abs(leftAvg - rightAvg);

            // Update our best answer if we found a smaller difference
            if (currentDiff < minDiff) {
                minDiff = currentDiff;
                bestIndex = i;
            }
        }

        return bestIndex;
    }
}