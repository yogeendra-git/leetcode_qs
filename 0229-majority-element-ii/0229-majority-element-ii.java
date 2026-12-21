class Solution {
    public List<Integer> majorityElement(int[] nums) {
        ArrayList<Integer> arr=new ArrayList<>();
        Map<Integer,Integer> map=new HashMap<>();
        for(int i:nums){
            map.put(i,map.getOrDefault(i,0)+1);

        }
        int n=nums.length/3;
        for(int m:map.keySet()){
            if(map.get(m)>n){
                arr.add(m);
            }
        }
        return arr;
    }
}