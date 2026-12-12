class Solution {
    public int lowerBound(int[] nums, int n,int target){
        int mid,low=0,high=n-1,ans=n;
        while(low<=high){
            mid=(low+high)/2;
            if(nums[mid]>=target){
                ans=mid;
                high=mid-1;
            }
            else
                low=mid+1;
        }
        return ans;
    }
    public int upperBound(int[] nums,int n,int target){
        int mid,low=0,high=n-1,ans=n;
        while(low<=high){
            mid=(low+high)/2;
            if(nums[mid]>target){
                ans=mid;
                high=mid-1;
            }
            else
                low=mid+1;
        }
        return ans;
    }
    public int[] searchRange(int[] nums, int target) {
        int[] a=new int[2];
        int n=nums.length;
        int lb=lowerBound(nums,n,target);
        if(lb==n || nums[lb]!=target){
            a[0]=-1;
            a[1]=-1;
            return a;
        }
        int ub=upperBound(nums,n,target);
        a[0]=lb;
        a[1]=ub-1;
        return a;
    }
}