class Solution {
    public int secondHighest(String s) {
        int max=0;
        for(int i=0;i<s.length();i++){
            if(Character.isDigit(s.charAt(i))){
                max=Math.max(max,s.charAt(i)-'0');
            }
        }
        int Secondmax=-1;
        for(int i=0;i<s.length();i++){
            if(Character.isDigit(s.charAt(i)) && s.charAt(i)-'0'==max ){
                continue;
            }
            else{
                 if(Character.isDigit(s.charAt(i))){
                Secondmax=Math.max(Secondmax,s.charAt(i)-'0');
            }}
        }
   
        return Secondmax;
    }
}