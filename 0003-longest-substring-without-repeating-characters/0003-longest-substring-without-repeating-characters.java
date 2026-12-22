class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashMap<Character,Integer> map = new HashMap<>();
        int len = 0;
        int start = 0;
        for(int end = 0;end<s.length();end++){
            map.put(s.charAt(end),map.getOrDefault(s.charAt(end),0)+1);
            while(map.get(s.charAt(end))>1){
                map.put(s.charAt(start),map.get(s.charAt(start))-1);
                start++;
            }
            len = Math.max(len,end-start+1);
        }
        return len;
    }
}