class Solution {
    public boolean isPalindrome(int x) {
        int num=0;
        int n=x;
        if(x<0)
            return false;
        while(x!=0){
            int rem=x%10;
            num=num*10+rem;
            x/=10;
        }
        if(n==num)
            return true;
        else
            return false;
    }
}