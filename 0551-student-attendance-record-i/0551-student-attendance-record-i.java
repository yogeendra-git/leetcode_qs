class Solution {
    public boolean checkRecord(String s) {
        int absent=0;
        int late=0;

        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(ch=='A') absent++;
            if(ch=='L') late++;
            else late=0;
            if(late>=3 || absent>=2){
                return false;
            }
        }return true;
    }
}