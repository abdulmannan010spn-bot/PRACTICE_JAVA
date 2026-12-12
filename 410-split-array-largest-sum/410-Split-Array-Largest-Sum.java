class Solution {

    public boolean isValid(int[] nums, int k, int mid) {

        int subarrays = 1;
        int sum = 0;

        for(int i = 0; i < nums.length; i++) {

            if(nums[i] > mid) {
                return false;
            }

            if(sum + nums[i] <= mid) {
                sum += nums[i];
            }
            else {
                subarrays++;
                sum = nums[i];
            }
        }

        return subarrays <= k;
    }

    public int splitArray(int[] nums, int k) {

        int low = 0;
        int high = 0;

        for(int i = 0; i < nums.length; i++) {
            low = Math.max(low, nums[i]);
            high += nums[i];
        }

        int ans = -1;

        while(low <= high) {

            int mid = low + (high - low) / 2;

            if(isValid(nums, k, mid)) {
                ans = mid;
                high = mid - 1;
            }
            else {
                low = mid + 1;
            }
        }

        return ans;
    }
}