class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        int n = nums.length;
        List<List<Integer>> ans = new ArrayList<>();
        Set<List<Integer>> st = new HashSet<>();

        Arrays.sort(nums);
        for(int i=0;i<n-2;i++){
            int j = i+1;
            int k = n-1;
            while(j<k){
                if(nums[i] + nums[j] +nums[k]== 0){
                    List<Integer> temp = Arrays.asList(nums[i],nums[j],nums[k]);
                    st.add(temp);
                    j++;
                    k--;
                }
                else {
                    if(nums[i] + nums[j] + nums[k] > 0) k--;
                    else j++;
                }
                // while(j<k && nums[j]==nums[j+1]) j++;
                // while(j<k && nums[k]==nums[k-1]) k--;
            }
        }
        for(List<Integer> it : st){
            ans.add(it);
        }
        return ans;
    }
}