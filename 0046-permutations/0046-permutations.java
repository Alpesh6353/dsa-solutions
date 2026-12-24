class Solution {
    public void reverse(int[] nums,int i,int j){
        while(i<j){
            int temp = nums[i];
            nums[i] = nums[j];
            nums[j] = temp;
            i++;
            j--;
        }
    }
    public List<List<Integer>> per(int[] nums,List<List<Integer>> ans){
        int n = nums.length;
        int pivot = -1;
        for(int i=n-1;i>0;i--){
            if(nums[i-1]<nums[i]){
                pivot = i-1;
                break;
            }
        }
        if(pivot==-1){
            reverse(nums,0,n-1);
            List<Integer> list = new ArrayList<>(nums.length);
            for (int num : nums) {
            list.add(num);
            }

        ans.add(list);
            return ans;
        }
        for(int i=n-1;i>=0;i--){
            if(nums[pivot]<nums[i]){
                int temp = nums[i];
                nums[i] = nums[pivot];
                nums[pivot] = temp;
                break;
            }
        }
        reverse(nums,pivot+1,n-1);
        List<Integer> list = new ArrayList<>(nums.length);
        for (int num : nums) {
            list.add(num);
        }

        ans.add(list);
        return per(nums,ans);
    }
    public List<List<Integer>> permute(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> ans = new ArrayList<>();
        return per(nums,ans);
    }
}