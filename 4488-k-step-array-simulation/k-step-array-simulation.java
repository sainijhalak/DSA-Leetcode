import java.util.Arrays;

class Solution {
    public int[] simulateArray(int[] nums, int k) {
        while (k > 0) {
            int[] up = Arrays.copyOf(nums, nums.length);

            for (int i = 0; i < nums.length; i++) {
                if(i > 0 && nums[i] > nums[i - 1] && i < nums.length - 1 && nums[i] <= nums[i + 1]) continue;
                if (i > 0 && nums[i] > nums[i - 1]) {
                    up[i] = nums[i] + 1;
                }
                 if (i < nums.length - 1 && nums[i] <= nums[i + 1]) {
                    up[i] = nums[i] - 1;
                }
            }

            nums = up;
            k--;
        }
        return nums;
    }
}