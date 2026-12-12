class Solution {
    public int threeSumClosest(int[] nums, int target) {
       int n = nums.length;
       Arrays.sort(nums);
       int ans = 0;
       int prev = Integer.MAX_VALUE;
       for(int i=0;i<n-2;i++){
        int j=i+1;
        int k=n-1;
        while(j<k){
            int sum = nums[i] + nums[j] + nums[k];
            int diff = 0;
            if(sum==target) return target;
            if(sum < target){
                diff = target - sum;
                j++;
            }
            else if(sum > target){
                diff = sum - target;
                k--;
            }
            if(prev>diff){
                ans = sum;
                prev = diff;
                }
            }
       }
       return ans;
    }
}