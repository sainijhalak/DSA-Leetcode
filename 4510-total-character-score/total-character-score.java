class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int[] arr=new int[26];
        for(int i=0;i<word.length();i++){
            arr[word.charAt(i)-'a']++;
        }
        int ans=0;
        for(int i=0;i<chars.length();i++){
            if(arr[chars.charAt(i)-'a']<=limits[i]) ans=ans+arr[chars.charAt(i)-'a'];
            else ans=ans+limits[i];
        }
        return ans;
    }
}