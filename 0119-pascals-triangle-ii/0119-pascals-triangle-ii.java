class Solution {
    public List<Integer> getRow(int rowIndex) {
        List<Integer> res=new ArrayList<>();
        long ans=1;
        res.add((int) ans);
        for(int col=1;col<=rowIndex;col++){
            ans=ans*(rowIndex-col+1)/col;
            res.add((int) ans);
        }
        return res;
    }
}