class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        int i = 0;
        while(i < nums.length){
            int corrIdx = nums[i] - 1;
            if(nums[i] <= nums.length && nums[i] != nums[corrIdx]){
                swap(nums, i, corrIdx);
            }else{
                i++;
            }
        }
        List<Integer> ans = new ArrayList<>();

        for(int idx = 0; idx < nums.length; idx++){
            if(nums[idx] != idx + 1){
                ans.add(idx + 1);
            }
        }
        return ans;
    }
    void swap(int[] nums, int first, int second){
        int temp = nums[first];
        nums[first] = nums[second];
        nums[second] = temp;
    }
}