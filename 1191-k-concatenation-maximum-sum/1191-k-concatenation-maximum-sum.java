class Solution {
    private static final long MOD = 1_000_000_007L;

    public int kConcatenationMaxSum(int[] arr, int k) {
        long totalSum = 0;
        for (int num : arr) {
            totalSum += num;
        }

        // Empty subarray has sum 0, so floor Kadane's result at 0
        long kadaneOne = Math.max(0L, kadane(arr));
        if (k == 1) {
            return (int) (kadaneOne % MOD);
        }

        long maxPrefix = Math.max(0L, maxPrefixSum(arr));
        long maxSuffix = Math.max(0L, maxSuffixSum(arr));
        long crossSum = maxSuffix + maxPrefix;

        long best;
        if (totalSum > 0) {
            // Take full middle copies (k - 2) plus best suffix + best prefix
            best = Math.max(kadaneOne, crossSum + (k - 2L) * totalSum);
        } else {
            // Adding extra full arrays with non-positive sum won't help beyond 2 copies
            best = Math.max(kadaneOne, crossSum);
        }

        return (int) (Math.max(0L, best) % MOD);
    }

    private long kadane(int[] arr) {
        long current = 0;
        long best = Long.MIN_VALUE;
        for (int num : arr) {
            current = Math.max((long) num, current + num);
            best = Math.max(best, current);
        }
        return best;
    }

    private long maxPrefixSum(int[] arr) {
        long sum = 0;
        long best = Long.MIN_VALUE;
        for (int num : arr) {
            sum += num;
            best = Math.max(best, sum);
        }
        return best;
    }

    private long maxSuffixSum(int[] arr) {
        long sum = 0;
        long best = Long.MIN_VALUE;
        for (int i = arr.length - 1; i >= 0; i--) {
            sum += arr[i];
            best = Math.max(best, sum);
        }
        return best;
    }
}