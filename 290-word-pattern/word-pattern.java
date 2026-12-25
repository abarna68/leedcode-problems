class Solution {
    public boolean wordPattern(String pattern, String s) {
        String[] s1=s.split(" ");
        if(pattern.length()!=s1.length){
            return false;
        }
        for(int i=0;i<pattern.length();i++){
            for(int j=i+1;j<pattern.length();j++){
            if((pattern.charAt(i)==pattern.charAt(j))!=s1[i].equals(s1[j])){
                return false;
            }
        }
        }
        return true;
    }
}