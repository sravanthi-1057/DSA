class Solution {
    public int majorityElement(int[] nums) {
        int cnt=0,ele=0;
        for(int i=0;i<nums.length;i++){
            if(cnt==0){
                ele=nums[i];
                cnt=1;
            }
            else if(nums[i]==ele)
                cnt++;
            else
                cnt--;
        }
        int cnt1=0;
        for(int i=0;i<nums.length;i++){
            if(ele==nums[i])
                cnt1++;
        }
        if(cnt1>0){
            return ele;
        }
        return -1;
    }
}