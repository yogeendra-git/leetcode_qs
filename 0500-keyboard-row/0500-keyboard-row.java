class Solution {
    public String[] findWords(String[] words) {
        ArrayList<String> ans=new ArrayList<>();

        String fr="qwertyuiop";
        String sr="asdfghjkl";
        String tr="zxcvbnm";
        for(String w:words){
            String s=w.toLowerCase();
            int row=0;
            if(fr.indexOf(s.charAt(0))!=-1){
                row =1;
            }
            else if(sr.indexOf(s.charAt(0))!=-1){
                row =2;
            }
            else{
                row =3;
            }
            boolean flag=true;
            for(char ch:s.toCharArray()){
                if (row == 1 && fr.indexOf(ch) == -1 ||
                    row == 2 && sr.indexOf(ch) == -1 ||
                    row == 3 && tr.indexOf(ch) == -1) {
                    flag = false;
                    break;
                }
            }
            if(flag){
                ans.add(w);
            }
        }return ans.toArray(new String[0]);
    }
}