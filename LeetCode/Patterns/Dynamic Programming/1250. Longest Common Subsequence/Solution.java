class Solution {
    int rec(String s1, String s2, int i , int j,int[][] memo){
        if(i == s1.length() || j == s2.length()){
            return 0;
        }
        else if(memo[i][j] != -1){
            return memo[i][j];
        }
        else if(s1.charAt(i) == s2.charAt(j)){
            memo[i][j] = 1 + rec(s1,s2,i+1,j+1,memo);
        }
        else{
            memo[i][j] = Math.max(rec(s1,s2,i+1,j,memo) , rec(s1,s2,i,j+1,memo));
        }
        return memo[i][j];
    }   
    public int longestCommonSubsequence(String text1, String text2) {
        int[][] memo = new int[text1.length()][text2.length()];

        for(int[] row : memo){
            Arrays.fill(row,-1);
        }
        return rec(text1,text2,0,0,memo);
    }
}