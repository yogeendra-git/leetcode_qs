class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashSet<Integer> h=new HashSet<>();
        
        for(int i:bulbs){
            if(h.contains(i)) h.remove(i);
            else h.add(i);
        }
        List<Integer> res=new ArrayList<>(h);
        Collections.sort(res);
        return res;
        
    }
}