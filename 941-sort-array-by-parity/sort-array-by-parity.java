class Solution {
    public int[] sortArrayByParity(int[] nums) {
        int[] ans = new int[nums.length];
        int left = 0;
        int right = nums.length - 1;

        for(int num : nums){
            if(num % 2 == 0){
                ans[left] = num;
                left++;
            }else{
                ans[right] = num;
                right--;
            }
        }
        return ans;
    }
}