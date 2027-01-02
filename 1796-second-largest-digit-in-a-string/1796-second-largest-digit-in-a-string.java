class Solution {
    public int secondHighest(String s) {
        int max = Integer.MIN_VALUE;
        int secMax = Integer.MIN_VALUE;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)-'0'>9){
                continue;
            }
            if((s.charAt(i)-'0')>max){
                secMax = max;
                max = s.charAt(i)-'0';
            }
            if((s.charAt(i)-'0')>secMax && (s.charAt(i)-'0')<max){
                secMax = s.charAt(i)-'0';
            }
        }
        if(secMax==Integer.MIN_VALUE){
            return -1;
        }
        return secMax;
    }
}