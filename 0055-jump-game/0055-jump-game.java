class Solution {
    public boolean canJump(int[] nums) {
        int n = nums.length;
        if(n==1) return true;
        int maxind = 0;
        for(int i=0; i<n; i++){
            if(i > maxind) return false;
            int sum = i + nums[i];
            maxind = Math.max(maxind, sum);
        }
        return maxind>=n-1 ? true : false;
    }
}