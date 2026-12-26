class Solution {
    public int countPrimes(int n) {
        int c=0;
        for(int i=2;i<n;i++){
            boolean found=true;
            if(i>2&&i%2==0){
                continue;
            }
            for(int j=3;j*j<=i;j+=2){
                if(i%j==0){
                    found=false;
                    break;
                }
            }
            if(found){
                c++;
            }
        }
        return c;
    }
}   