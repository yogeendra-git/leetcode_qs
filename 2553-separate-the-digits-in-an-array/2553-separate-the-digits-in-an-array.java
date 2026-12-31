class Solution {
    public int[] separateDigits(int[] nums) {
        List<Integer> res=new ArrayList<>();
        for(int n:nums){
            List<Integer> temp=new ArrayList<>();
            while(n>0){
                int d=n%10;
                temp.add(d);
                n=n/10;
            }
            for(int i=temp.size()-1;i>=0;i--){
                res.add(temp.get(i));
            }
        }int[] ans=new int[res.size()];
        for(int i=0;i<res.size();i++){
            ans[i]=res.get(i);
        }return ans;
    }
}