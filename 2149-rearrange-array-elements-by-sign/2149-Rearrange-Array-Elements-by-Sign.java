class Solution {
    public int[] rearrangeArray(int[] nums) {

        int PositiveIndex=0;
        int NegativeIndex=1;

        int[] result = new int[nums.length];

        for(int i=0; i<nums.length; i++){
            if(nums[i]<0){
                result[NegativeIndex] = nums[i];
                NegativeIndex+=2;
            }

            else{

                result[PositiveIndex]= nums[i];
                PositiveIndex+=2;

            }
        }

        return result;
        
    }

   
}