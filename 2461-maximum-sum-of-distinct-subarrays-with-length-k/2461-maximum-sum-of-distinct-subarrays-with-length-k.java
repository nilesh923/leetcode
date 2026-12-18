class Solution {
    public long maximumSubarraySum(int[] nums, int k) {
       long max = 0;
       long sum=0;
       int dupli = 0;
       int m=0;
       HashMap<Integer,Integer> map = new HashMap<>();

       for(int i =0;i<k;i++){
         if(!map.containsKey(nums[i])){
            map.put(nums[i],0);
         }
         map.put(nums[i],map.get(nums[i])+1);
         sum = sum+nums[i];
         if(map.get(nums[i])>1){
            dupli = dupli +1;
         }
        
        }
        if(dupli ==0){
            max = Math.max(max,sum);
        }
        for(int j = k;j<nums.length;j++){
            if(!map.containsKey(nums[j])){
                map.put(nums[j],0);
            }
             map.put(nums[j],map.get(nums[j])+1);
             sum = sum+nums[j];
         if(map.get(nums[j])>1){
            dupli = dupli +1;
         }
         if(map.get(nums[m])>1){
            dupli = dupli -1;
         }
        if(map.containsKey(nums[m])){
        map.put(nums[m],map.get(nums[m])-1);
        }
        sum = sum-nums[m];
        m = m+1;
        if(dupli ==0){
            max = Math.max(max,sum);
        }
        }
       

    return max;
    }
}