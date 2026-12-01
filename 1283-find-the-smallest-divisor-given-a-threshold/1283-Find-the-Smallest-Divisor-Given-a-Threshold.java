class Solution {
    public int smallestDivisor(int[] nums, int threshold) {
        int n = nums.length;
        int low = 1;
        int high = 0;

        for(int i=0; i<n; i++){
            high = Math.max(high,nums[i]);
        }

        int ans = high;

    while(low<=high){
        int mid = (low + high)/2;

        int sum = 0;

        for (int i = 0; i < n; i++) {

            int result = nums[i]/mid;

            if(nums[i]%mid!=0){
                result++;
            }
            sum = sum + result;
        }

        if(sum<=threshold){
            ans = mid;
            high = mid-1;
        }

        else{
            low = mid+1;
        }
    }

    return ans;        

    }
}