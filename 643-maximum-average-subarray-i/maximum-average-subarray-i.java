class Solution {
    public double findMaxAverage(int[] nums, int k) {
        double max=Double.NEGATIVE_INFINITY;
       for(int i=0;i<=nums.length-k;i++){
        int sum=0;
        int j=i;
        while(j<i+k){
              sum+=nums[j];
              j++;
        }
        double avg=(double)sum/k;
        max=Math.max(avg,max);
       } 
       return max;
    }
}