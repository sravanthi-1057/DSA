class Solution {
    public int sumByD(int[] nums, int div){
        int sum=0,n=nums.length;
        for(int i=0;i<nums.length;i++){
            sum+=Math.ceil((double)nums[i]/(double)div);
        }
        return sum;
    }
    public int smallestDivisor(int[] nums, int threshold) {
        int low=1,high=Arrays.stream(nums).max().getAsInt(),ans=-1,mid;
        while(low<=high){
            mid=(low+high)/2;
            if(sumByD(nums,mid)<=threshold){
                ans=mid;
                high=mid-1;
            }
            else
                low=mid+1;
        }
        return ans;
    }
}