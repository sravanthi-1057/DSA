class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> values=new HashSet<>();
        for(int value: nums)
            values.add(value);
        int longest=0;
        for(int value: values){
            if(values.contains(value-1))
                continue;
            int curr_len=1;
            int next_value=value+1;
            while(values.contains(next_value)){
                curr_len++;
                next_value++;
            }
            longest=Math.max(longest,curr_len);
        }
        return longest;
    }
}