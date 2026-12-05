class Solution {
    public int shipWithinDays(int[] weight, int days) {
        int low = 0;
        int high = 0;

        for(int i=0; i<weight.length; i++){
            low = Math.max(low,weight[i]);
            high = high + weight[i];
        }

        while(low<high){
            int mid = (low+high)/2;

            int totaldays = 1;
            int sum = 0;

            for(int i=0; i<weight.length; i++){
                if(sum+weight[i]<=mid){
                    sum = sum + weight[i];
                }

                else{
                    totaldays++;
                    sum = weight[i];
                }
            }

            if(totaldays<=days){
                high = mid;
            }

            else{
                low = mid+1;
            }
        }

        return low;
    }
}