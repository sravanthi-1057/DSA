class Solution {
    public List<Integer> majorityElement(int[] nums) {
        ArrayList<Integer> a=new ArrayList<>();
        int cnt1=0,cnt2=0;
        int ele1=0,ele2=0;
        for(int i=0;i<nums.length;i++){
            if(cnt1==0 && nums[i]!=ele2){
                cnt1=1;
                ele1=nums[i];
            }
            else if(cnt2==0 && nums[i]!=ele1){
                cnt2=1;
                ele2=nums[i];
            }
            else if(ele1==nums[i])
                cnt1++;
            else if(ele2==nums[i])
                cnt2++;
            else{
                cnt1--;
                cnt2--;
            }
        }
        int c1=0,c2=0;
        for(int i=0;i<nums.length;i++){
            if(ele1==nums[i])
                c1++;
            else if(ele2==nums[i])
                c2++;
        }
        if(c1>=(nums.length/3)+1)
            a.add(ele1);
        if(c2>=(nums.length/3)+1)
            a.add(ele2);
        return a;
    }
}