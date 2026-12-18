class Solution {
    public double findMaxAverage(int[] nums, int k) {
     double avg;
     int sum =0;
     int max=Integer.MIN_VALUE;
     //int m =0;

     for(int i =0;i<k;i++){
        sum = sum + nums[i];
     }
    max = Math.max(sum,max);
   // avg = max/k;
    for(int j=k;j<nums.length;j++){
        sum = sum + nums[j];
        sum = sum - nums[j-k];
        max = Math.max(sum,max);
    }
    //System.out.println(avg);
    System.out.println(max);
    avg = (double)max /k;
    System.out.println(avg);
    return avg;  
    }
}