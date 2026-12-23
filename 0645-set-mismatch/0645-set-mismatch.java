class Solution {
    public int[] findErrorNums(int[] nums) {
        HashSet<Integer> h=new HashSet<>();
        int[] arr=new int[2];
        for(int i:nums){
            if(!h.add(i)){
                arr[0]=i;
            }
        }
        for(int i=0;i<=nums.length;i++){
            if(!h.contains(i)){
                arr[1]=i;
            }
        }return arr;
    }
}