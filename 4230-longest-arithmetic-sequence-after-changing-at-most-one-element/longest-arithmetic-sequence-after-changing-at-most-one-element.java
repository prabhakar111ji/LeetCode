class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        int[] left = new int[n];
        int[] right = new int[n];

        left[0] = 1;
        if (n > 1) {
            left[1] = 2;
        }
        for (int i = 2; i < n; i++) {
            if (nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 2;
            }
        }

        right[n - 1] = 1;
        if (n > 1) {
            right[n - 2] = 2;
        }
        for (int i = n - 3; i >= 0; i--) {
            if (nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 2;
            }
        }

        int ans = Math.min(n, 2);
        for (int i = 0; i < n; i++) {
            ans = Math.max(ans, left[i]);
            if (i + 1 < n) {
                ans = Math.max(ans, left[i] + 1);
            }
            if (i - 1 >= 0) {
                ans = Math.max(ans, right[i] + 1);
            }
        }

        for (int i = 1; i < n - 1; i++) {
            int span = nums[i + 1] - nums[i - 1];
            if (span % 2 == 0) {
                int diff = span / 2;
                int l = (i >= 2 && nums[i - 1] - nums[i - 2] == diff) ? left[i - 1] : 1;
                int r = (i + 2 < n && nums[i + 2] - nums[i + 1] == diff) ? right[i + 1] : 1;
                ans = Math.max(ans, l + r + 1);
            }
        }

        return ans;
    }
}
