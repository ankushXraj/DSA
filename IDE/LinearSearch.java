// Input: nums = [10, 20, 30, 40, 50], target = 30

// Output: 2

// Explanation: The target element 30 is present at index 2, so the answer is 2.

public class LinearSearch {
    public static void main(String[] args) {

        int arr[] = { 10, 20, 30, 40, 50 };
        int target = 70;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                System.out.println("found at index no" + i);
                return;

            }
        }

        System.out.println("not found");

    }
} 
  // expected output: not found