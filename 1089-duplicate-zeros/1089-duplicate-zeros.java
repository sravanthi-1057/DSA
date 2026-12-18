class Solution {
    public void duplicateZeros(int[] arr) {
        int i=0,j=0;
        for(i=0;i+j<arr.length;++i)
            j+=arr[i]==0?1:0;
        for(i=i-1;j>0;--i){
            if(i+j<arr.length)
                arr[i+j]=arr[i];
            if(arr[i]==0)
                arr[i+ --j]=arr[i];
        }
    }
}