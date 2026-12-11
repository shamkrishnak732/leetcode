class Solution {
    public int missingNumber(int[] nums) {
        int rec =0;
        for(int i =0;i<nums.length ;i++){
            rec+= i -nums[i]+1;
        }
        return rec;
    }
}