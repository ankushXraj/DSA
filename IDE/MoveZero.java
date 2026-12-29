class Solution {
    public void moveZeroes(int[] nums) {
        int j = 0;                              // j ek pointer hai jo non-zero elements ko track karega

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 0) {                   // check karega ki current element zero nahi hai
                int temp = nums[i];
                nums[i] = nums[j];                  // yahan hum current element aur j position wale element ko swap karte hain
                nums[j] = temp;
                j++;
                  }
                        }
    }
}

public class MoveZero {
    public static void main(String[] args) {
        int[] nums = {0, 1, 0, 3, 12};

        Solution solution = new Solution();
        solution.moveZeroes(nums);

        for (int num : nums) {
            System.out.print(num + " ");
        }
    }
}