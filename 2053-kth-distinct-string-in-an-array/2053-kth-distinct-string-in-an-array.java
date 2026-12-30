class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String,Integer> h=new HashMap<>();
        
        for(String a:arr){
            h.put(a,h.getOrDefault(a,0)+1);
        }
        
        for(String a:arr){
            if(h.get(a)==1){
                k--;
                if(k==0) return a;
            }
        }return "";
    }
}