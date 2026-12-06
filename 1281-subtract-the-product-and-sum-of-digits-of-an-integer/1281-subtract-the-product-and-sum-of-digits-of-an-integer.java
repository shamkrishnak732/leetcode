class Solution {
    public int subtractProductAndSum(int n) {
       int sum =0;
       int pd = 1;
       while(n>0){
        int digit = n%10;
        sum+=digit;
        pd*=digit;
        n/=10;
 } 
 return pd-sum;
    }
}