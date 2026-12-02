class Solution {
    public int missingNumber(int[] nums) {
        int i = 0;
        while(i < nums.length){
            int corrIdx = nums[i];
            if(nums[i] < nums.length && nums[i] != nums[corrIdx]){
                swap(nums, i, corrIdx);
            }else{
                i++;
            }
        }

        for(int idx = 0; idx < nums.length; idx++){
            if(nums[idx] != idx){
                return idx;
            }
        }
        return nums.length;
    }
    void swap(int[] nums, int first, int second){
        int temp = nums[first];
        nums[first] = nums[second];
        nums[second] = temp;
    }
}