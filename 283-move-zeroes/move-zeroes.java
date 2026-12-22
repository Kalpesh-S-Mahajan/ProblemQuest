class Solution {
    public void moveZeroes(int[] nums) {
        int Left=0;
        for (int right =0;right < nums.length ; right++){
            if(nums[right]!= 0) {
                int temp=nums[Left];
                nums[Left]=nums[right];
                nums[right]=temp;

                Left++;

            }
        }
        
    }
}