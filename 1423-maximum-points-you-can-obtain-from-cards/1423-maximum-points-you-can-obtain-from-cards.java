class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int n = cardPoints.length;
        int sum = 0;
        for(int i=0;i<k;i++) sum += cardPoints[i];
        int maxsum = sum;
        int i = k-1;
        int j = n-1;
        while(i>=0){
            int temp = sum + cardPoints[j] - cardPoints[i];
            maxsum = Math.max(maxsum,temp);
            sum = temp;
            i--;
            j--;
        }
        return maxsum;
    }
}