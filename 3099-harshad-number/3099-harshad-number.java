class Solution {
    public int sumOfTheDigitsOfHarshadNumber(int x) {
        int sum=0;
        int or=x;
        while(x>0){
            int digit=x%10;
            sum+=digit;
            x=x/10;

        }
        if(or%sum!=0){
            return -1;
        } 
        else{
            return sum;
        }
    }
}