class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int n = nums.length;
        double sum = 0;
        int j = -1;
        for(int i=0;i<k;i++){
            sum += nums[i];
            j = i;
        }
        double fans = sum/k;
        int i = 0;
        j = j+1;
        while(j<n){
            double temp = sum + nums[j] - nums[i];
            double avg = temp/k;
            if(avg >= fans){
                fans = avg;
                sum = temp;
                i++;
                j++;
            }  
            else {
                sum = temp;
                i++;
                j++;
            }
        }
        return fans;
    }
}