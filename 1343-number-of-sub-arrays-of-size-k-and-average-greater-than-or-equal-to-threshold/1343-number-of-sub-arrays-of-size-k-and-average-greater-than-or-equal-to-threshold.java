class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        int n = arr.length;
        int sum = 0 ;
        for(int i=0;i<k;i++){
            sum += arr[i];
        }
        int res = sum/k;
        int count = 0;
        if(res >= threshold) count++;
        int i = 0;
        int j = k;
        while(j<n){
            int temp = sum + arr[j] - arr[i];
            int avg = temp/k;
            if(avg>=threshold) count++;
            sum = temp;
            i++;
            j++;
        }
        return count;
    }
}