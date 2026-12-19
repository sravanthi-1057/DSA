class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> ansRow=new ArrayList<>();
        for(int i=1;i<=numRows;i++){
            int ans=1;
            List<Integer> row=new ArrayList<>();
            row.add(1);
            for(int col=1;col<i;col++){
                ans=ans*(i-col);
                ans=ans/col;
                row.add(ans);
            }
            ansRow.add(row);
        }
        return ansRow;
    }
}