class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        int n = nums.length;
        List<List<Integer>> ans = new ArrayList<>();
        Set<List<Integer>> st = new HashSet<>();
        Arrays.sort(nums);
        for(int i=0;i<n-3;i++){
            for(int j=i+1;j<n-2;j++){
                int k=j+1;
                int l=n-1;
                while(k<l){
                    long sum = (long)nums[i] + nums[j] + nums[k] + nums[l] ;
                    if(sum == target){
                    List<Integer> temp = Arrays.asList(nums[i],nums[j],nums[k],nums[l]);
                    st.add(temp);
                    k++;
                    l--;
                    }
                    else if( sum > target) l--;
                    else k++;
                }
            }
        }
        for(List<Integer> it : st){
            ans.add(it);
        }
        return ans;
    }
}