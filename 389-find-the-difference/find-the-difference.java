class Solution {
    public char findTheDifference(String s, String t) {
        for(int i=0;i<s.length();i++){
            int j=t.indexOf(s.charAt(i));
            if(j!=-1){
                t=t.substring(0,j)+t.substring(j+1);
            }
        }
            return t.charAt(0);
    }
}