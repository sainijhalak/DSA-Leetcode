class Solution {
    public String replaceDigits(String s) {
        char[] arr = s.toCharArray();
        String ans = "";
        char prev = arr[0];

        for (int i = 0; i < arr.length; i++) {
            if (Character.isLetter(arr[i])) {
                ans = ans + arr[i];
                prev = arr[i]; 
            } else {
                int n = arr[i] - '0';
                char c = (char) (prev + n); 
                ans = ans + c;
                prev = c; 
            }
        }
        return ans;
    }
}