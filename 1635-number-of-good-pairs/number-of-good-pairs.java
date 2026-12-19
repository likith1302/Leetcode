class Solution {
    public int numIdenticalPairs(int[] nums) {
        int c=0;
        int n=nums.length;
        for(int i=0;i<n;i++){
            int right=n-1;
            int left=i;
            while(left<right){
                if(nums[left]==nums[right]){
                    c++;
                }
                right--;
            }
        }
        return c;

    }
}