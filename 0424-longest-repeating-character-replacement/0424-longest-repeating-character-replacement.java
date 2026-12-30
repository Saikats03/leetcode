class Solution {
    public int characterReplacement(String s, int k) {
        int[] freq=new int[26];
        int i=0;
        int maxFreq=0;
        int maxLen=0;

        for(int j=0;j<s.length();j++){
            char ch=s.charAt(j);
            freq[ch-'A']++;
            maxFreq=Math.max(maxFreq,freq[ch-'A']);
            int windowLen=j-i+1;
            if(windowLen-maxFreq>k){
                freq[s.charAt(i)-'A']--;
                i++;
            }
            maxLen=Math.max(maxLen,j-i+1);
        }
        return maxLen;
    }
}