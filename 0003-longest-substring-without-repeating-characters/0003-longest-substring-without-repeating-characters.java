class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashSet<Character> hs=new HashSet<>();

        int ans=0;
        int i=0,j=0;
        int n=s.length();

        while(j<n){
            if(!hs.contains(s.charAt(j))){
                hs.add(s.charAt(j));
                ans=Math.max(ans,j-i+1);
                j++;
            }
            else{
                while(i<j && hs.contains(s.charAt(j))){
                    hs.remove(s.charAt(i));
                    i++;
                }
            }
        }
        return ans;
    }
}