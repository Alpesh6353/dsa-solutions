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
                    int left = nums[i];
                    int right = nums[j];
                    while(i<n-1 && nums[i] == left) i++;
                    while(j<n-1 && nums[j] == right) j++;
                }
            }
            else j++;
        }
        return cnt;
    }
}