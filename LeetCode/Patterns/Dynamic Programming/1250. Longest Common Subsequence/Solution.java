class Solution {
    int rec(String s1, String s2, int i , int j){
        if(s1.charAt(i) == '\0' || s2.charAt(j) == '\0'){
            return 0;
        }
        else if(s1.charAt(i) == s2.charAt(j)){
            return 1 + rec(s1,s2,i+1,j+1);
        }
        else{
            return Math.max(rec(s1,s2,i+1,j) , rec(s1,s2,i,j+1));
        }
    }   
    public int longestCommonSubsequence(String text1, String text2) {
        return rec(text1,text2,0,0);
    }
}