class Solution {
    public int findPairs(int[] nums, int k) {
        int n = nums.length;
        Arrays.sort(nums);
        int i=0;
        int j=1;
        int cnt = 0;
        while(j<n){
            if(i!=j){
                int diff = nums[j]-nums[i];
                if(diff<k) j++;
                else if(diff>k) i++;
                else {
                    cnt++;
                    
                    while(i<n-1 && nums[i] == nums[i+1]) i++;
                    while(j<n-1 && nums[j] == nums[j+1]) j++;

                    i++;
                    j++;
                }
            }
            else j++;
        }
        return cnt;
    }
}