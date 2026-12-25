class Solution {
    public boolean isSubsequence(String s, String t) {
        int i=0;
        int j=0;
        String d="";
                while(i<s.length()&&j<t.length()){
                    if(s.charAt(i)==t.charAt(j)){
                    d+=t.charAt(j);
                    i=i+1;
                }
                j++;
            }
        if(d.equals(s)){
            return true;
        }
        return false;
    }
}