class Solution {
    public int maxSubArray(int[] nums) {
        int temp=0, maxi=Integer.MIN_VALUE,start=0,end=0,sum=0;
        for(int i=0;i<nums.length;i++){
            sum+=nums[i];
            if(maxi<sum){
                maxi=sum;
                start=temp;
                end=i;
            }
            if(sum<0){
                sum=0;
                temp=i+1;
            }
        }
        return maxi;
    }
}