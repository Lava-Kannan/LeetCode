class Solution {
    public void nextPermutation(int[] nums) {

        int n = nums.length;

        // Finding pivot
        int i = n - 2;

        while (i >= 0 && nums[i] >= nums[i + 1]) {
            i--;
        }

        // Swapping next greater number with pivot
        if (i >= 0) {
            int j = n - 1;

            while (nums[j] <= nums[i]) {
                j--;
            }

            swap(nums, i, j);
        }

        // Reversing the suffix
        int left = i + 1;
        int right = n - 1;

        while (left < right) {
            swap(nums, left, right);
            left++;
            right--;
        }
    }

    // Swap function
    private void swap(int[] nums, int i, int j) {

        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}