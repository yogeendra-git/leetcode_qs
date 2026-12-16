class Solution {
    public boolean arrayStringsAreEqual(String[] word1, String[] word2) {
        StringBuilder a=new StringBuilder();
        StringBuilder b=new StringBuilder();
        for(String s:word1){
            a.append(s);
        }
        for(String f:word2){
            b.append(f);
        }return a.toString().equals(b.toString());
    }
}