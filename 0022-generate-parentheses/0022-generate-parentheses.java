class Solution {
    public void generate(List<String> ans,String temp,int left,int right,int n){
        if(right==n){
            ans.add(temp);
            return ;
        }
       if(left < n) generate(ans,temp + "(",left+1,right,n);
       if(right < left) generate(ans,temp + ")",left,right+1,n);
    }
    public List<String> generateParenthesis(int n) {
        List<String> ans = new ArrayList<>();

        generate(ans,"",0,0,n);
        return ans;
    }
}