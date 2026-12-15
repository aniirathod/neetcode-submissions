class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashMap<Integer, Integer> indices = new HashMap<>();

        for(int i = 0 ; i<nums.length; i++){
            if(indices.containsKey(nums[i])){
                return true;
            }

            indices.put(nums[i], i);
        }

        return false;
    }
}