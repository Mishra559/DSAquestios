class Solution {
    public int maxProductDifference(int[] nums) {

        // Arrays.sort(nums);

        // int n = nums.length;

        // return (nums[n-1]*nums[n-2]) - (nums[0]*nums[1]);

        int max = Integer.MIN_VALUE;
        int secondMax = Integer.MIN_VALUE;

        int min = Integer.MAX_VALUE;
        int secondMin = Integer.MAX_VALUE;

        for (int x : nums) {

            if (x > max) {
                secondMax = max;
                max = x;
            } else if (x > secondMax) {
                secondMax = x;
            }

            // Finding two minimum elements
            if (x < min) {
                secondMin = min;
                min = x;
            } else if (x < secondMin) {
                secondMin = x;
            }
        }

        return (max * secondMax) - (min * secondMin);

    }
}