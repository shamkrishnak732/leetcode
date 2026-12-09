class Solution {
    public int mySqrt(int x) {
       int j =0;
       while((long)j*j <= x){
        j++;
       } 
       return j-1;
    }
}