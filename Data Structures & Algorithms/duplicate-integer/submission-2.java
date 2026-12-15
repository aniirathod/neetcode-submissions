class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashSet<Integer> indices = new HashSet<>();

        for(int i = 0 ; i<nums.length; i++){
            if(!indices.add(nums[i])){
                return true;
            }
            indices.add(nums[i]);
            
        }

        return false;
    }
}