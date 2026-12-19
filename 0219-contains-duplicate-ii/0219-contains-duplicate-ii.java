class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        Set<Integer> set = new HashSet<>();
        
        for(int i =0;i<=k && i< nums.length;i++){
            if(!set.contains(nums[i])){
                set.add(nums[i]);
            }else{
                return true;
            }
        }
        for(int j=k+1;j<nums.length;j++){
            set.remove(nums[j-k-1]);
            if(!set.contains(nums[j])){
                set.add(nums[j]);
                
            }else{
                return true;
            }
       
        }
    return false;
    }
}