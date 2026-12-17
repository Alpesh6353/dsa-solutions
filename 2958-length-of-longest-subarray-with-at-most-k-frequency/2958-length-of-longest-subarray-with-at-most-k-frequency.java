class Solution {
    public int maxSubarrayLength(int[] nums, int k) {
        int n =  nums.length;
        if(n==k) return n;
        HashMap<Integer, Integer> map = new HashMap<>();
        int ans = -1;
        int i=0;
        int j=0;
        while(j<n){
            if(map.isEmpty()) map.put(nums[j++],1);
            else if(map.containsKey(nums[j])==false) map.put(nums[j++],1);
            else{
                int temp = map.get(nums[j]);
                if(temp < k){
                    temp++;
                    map.put(nums[j],temp);
                    j++;
                }
                else {
                    int le = j - i;
                    ans = Math.max(le,ans);
                    while( i < j && nums[j] != nums[i] ){
                        int temp2 = map.get(nums[i]);
                        map.put(nums[i],--temp2);
                        i++;
                    };
                    temp--;
                    map.put(nums[j],temp);
                    i++;
                }
            }
        }
        int le = j - i;
        ans = Math.max(le,ans);
        return ans;
    }
}