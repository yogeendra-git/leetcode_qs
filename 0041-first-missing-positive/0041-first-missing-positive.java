class Solution {
    public int firstMissingPositive(int[] nums) {
        Arrays.sort(nums);

        Set<Integer> set=new HashSet<>();
        for(int n:nums){
            set.add(n);
        }
        int miss=-1;
        for(int i=1;i<=nums.length+1;i++){
            if(!set.contains(i)){
                miss=i;
                break;
            }
        }return miss;
    }
}