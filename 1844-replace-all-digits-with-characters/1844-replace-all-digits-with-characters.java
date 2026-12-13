class Solution {
    public String replaceDigits(String s) {
        int n = s.length();
        char[] ans = new char[n];
        for(int i=0;i<n;i++){
            if(Character.isDigit(s.charAt(i))){
                ans[i] = (char)(s.charAt(i-1)+(s.charAt(i)-'0'));
            }
            else{
                ans[i] = s.charAt(i);
            }
        }
        return String.valueOf(ans);
    }
}