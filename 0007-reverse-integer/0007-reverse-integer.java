class Solution {
    public int reverse(int x) {
        int n=Math.abs(x);
        int num=0;
        while(n!=0){
            int rem=n%10;
            num=num*10+rem;
            n/=10;
        }
        if(x<0)
            return -num;
        else
            return num;
    }
}