class Solution {
    public int minimumAverageDifference(int[] nums) {

        long sum = 0;

        for(int i = 0; i < nums.length; i++) {
            sum += nums[i];
        }

        long count = 0;
        long mns = Long.MAX_VALUE;
        int ans = 0;

        for(int i = 0; i < nums.length; i++) {

            count += nums[i];

            long left = count / (i + 1);

            long right = 0;

            if(i != nums.length - 1) {
                right = (sum - count) / (nums.length - (i + 1));
            }

            long diff = Math.abs(left - right);

            if(diff < mns) {
                mns = diff;
                ans = i;
            }
        }

        return ans;
    }
}