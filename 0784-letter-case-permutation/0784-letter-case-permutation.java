class Solution {
    public void letter(List<String> ans,String s,StringBuilder sb,int i){
        if(i==s.length()){
            ans.add(sb.toString());
            return;
        }
        if(s.charAt(i) >= '0' && s.charAt(i) <= '9' ){
            letter(ans,s,sb,i+1);
            return ;
        }
        sb.setCharAt(i,Character.toLowerCase(s.charAt(i))); 
        letter(ans,s,sb,i+1);
        sb.setCharAt(i,Character.toUpperCase(s.charAt(i)));
        letter(ans,s,sb,i+1);
    }
    public List<String> letterCasePermutation(String s) {
        List<String> ans = new ArrayList<>();
        StringBuilder sb = new StringBuilder(s);
        letter(ans,s,sb,0);
        return ans;
    }
}