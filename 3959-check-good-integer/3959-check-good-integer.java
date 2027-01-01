class Solution {
    public boolean checkGoodInteger(int n) {
        int digitsum=0;
        int ssum=0;
        while(n>0){
            int digit=n%10;
            digitsum+=digit;
            ssum+=digit*digit;
            n=n/10;
        }
        if(Math.abs(digitsum-ssum)>=50){
            return true;
        }
        else{
            return false;
        }
    }
}