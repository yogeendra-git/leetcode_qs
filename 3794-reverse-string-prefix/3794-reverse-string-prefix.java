class Solution {
    public String reversePrefix(String s, int k) {
        String res=new StringBuilder(s.substring(0,k)).reverse().toString()+s.substring(k);
        return res;
    }
}