class Solution {
    public void rotate(int[] nums, int k) {
        int len = nums.length;
        k = k % len; // handle large k
        if (k == 0) return;

        // Step 1: Reverse entire array
        reverse(nums, 0, len - 1);
        // Step 2: Reverse first k elements
        reverse(nums, 0, k - 1);
        // Step 3: Reverse remaining n - k elements
        reverse(nums, k, len - 1);
    }

    private void reverse(int[] arr, int i, int j) {
        while (i < j) {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
    }
}
