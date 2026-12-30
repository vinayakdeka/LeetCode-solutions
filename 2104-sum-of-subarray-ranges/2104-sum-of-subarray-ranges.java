
class Solution {
    public long subArrayRanges(int[] nums) {
        return sumMax(nums) - sumMaxNegated(nums);
    }

    // Sum of maximums of all subarrays
    private long sumMax(int[] nums) {
        int n = nums.length;
        long sum = 0;
        int[] stack = new int[n];
        int top = -1;

        int[] left = new int[n];
        int[] right = new int[n];

        // Previous greater element
        for (int i = 0; i < n; i++) {
            while (top >= 0 && nums[stack[top]] <= nums[i]) {
                top--;
            }

            left[i] = (top == -1) ? -1 : stack[top];
            stack[++top] = i;
        }

        top = -1;

        // Next greater or equal element
        for (int i = n - 1; i >= 0; i--) {
            while (top >= 0 && nums[stack[top]] < nums[i]) {
                top--;
            }

            right[i] = (top == -1) ? n : stack[top];
            stack[++top] = i;
        }

        for (int i = 0; i < n; i++) {
            long l = i - left[i];
            long r = right[i] - i;

            sum += (long) nums[i] * l * r;
        }

        return sum;
    }

    // Sum of minimums = negative of maximums of negated array
    private long sumMaxNegated(int[] nums) {
        int[] neg = new int[nums.length];

        for (int i = 0; i < nums.length; i++) {
            neg[i] = -nums[i];
        }

        return sumMax(neg);
    }
}
