class Solution {
    public int countDigits(int num) {
        int count=0;
        int or=num;
        while(num>0){
            int digit=num%10;
            if(or%digit==0){
                count++;
            }
            num=num/10;
        }
        
        return count;
    }
}