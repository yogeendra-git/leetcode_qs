class Solution {
    public int[] numberGame(int[] nums) {
        
        List<Integer>ans=new ArrayList<>();
        for(int i:nums){
            ans.add(i);
        }
        int[] res=new int[nums.length];
        int k=0;
        while(!ans.isEmpty()){
            int alice=Collections.min(ans);
            ans.remove(Integer.valueOf(alice));
            int bob=Collections.min(ans);
            ans.remove(Integer.valueOf(bob));

            res[k++]=bob;
            res[k++]=alice;
        }
        return res;
    }
}