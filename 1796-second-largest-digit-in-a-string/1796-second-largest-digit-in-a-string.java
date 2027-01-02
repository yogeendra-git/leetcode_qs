class Solution {
    public int secondHighest(String s) {
        int f=-1;
        int se=-1;
        for(char c:s.toCharArray()){
            if(c>='0' && c<='9'){
                int d=c-'0';
                if(d>f){
                    se=f;
                    f=d;
                }
                else if(d<f && d>se){
                    se=d;
                }
            }
        }return se;
    }
}