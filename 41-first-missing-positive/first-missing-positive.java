class Solution {
    public int firstMissingPositive(int[] nums) {
        int i = 0;
        while(i < nums.length){
            int corrIdx = nums[i] - 1;
            if(nums[i] > 0 && nums[i] <= nums.length && nums[i] != nums[corrIdx]){
                swap(nums, i, corrIdx);
            }else{
                i++;
            }
        }

        for(int idx = 0; idx < nums.length; idx++){
            if(nums[idx] != idx + 1){
                return idx + 1;
            }
        }
        return nums.length + 1;
    }
    void swap(int[] nums, int first, int second){
        int temp = nums[first];
        nums[first] = nums[second];
        nums[second] = temp;
    }
}