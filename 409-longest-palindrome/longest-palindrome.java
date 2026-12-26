class Solution {
    public int longestPalindrome(String s) {
        HashSet<Character> set=new HashSet<>();
        int length=0;
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(set.contains(ch)){
                length=length+2;
                set.remove(ch);
            }
            else{
                set.add(ch);
            }
        }
        if(!set.isEmpty()){
            length=length+1;
        }
        return length;
    }
}