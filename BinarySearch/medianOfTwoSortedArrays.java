
class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {

        // Always perform binary search on the smaller array.
        // This ensures time complexity is O(log(min(m, n))).
        if (nums1.length > nums2.length) {
            return findMedianSortedArrays(nums2, nums1);
        }

        int m = nums1.length;
        int n = nums2.length;

        // Total elements that should be present on the left side.
        // For odd total size, left side will contain one extra element.
        int half = (m + n + 1) / 2;

        int low = 0;
        int high = m;

        while (low <= high) {

            // Number of elements selected from nums1 for left partition.
            int cut1 = low + (high - low) / 2;

            // Remaining elements required from nums2.
            int cut2 = half - cut1;

            // Boundary elements around the partitions.
            // Use MIN_VALUE / MAX_VALUE to handle empty partitions.

            int left1 = (cut1 == 0)
                    ? Integer.MIN_VALUE
                    : nums1[cut1 - 1];

            int right1 = (cut1 == m)
                    ? Integer.MAX_VALUE
                    : nums1[cut1];

            int left2 = (cut2 == 0)
                    ? Integer.MIN_VALUE
                    : nums2[cut2 - 1];

            int right2 = (cut2 == n)
                    ? Integer.MAX_VALUE
                    : nums2[cut2];

            // Valid partition condition:
            // Every element on the left must be <= every element on the right.
            if (left1 <= right2 && left2 <= right1) {

                // Odd number of elements:
                // Median is the maximum element on the left side.
                if ((m + n) % 2 == 1) {
                    return Math.max(left1, left2);
                }

                // Even number of elements:
                // Median is the average of:
                // Maximum element on left + Minimum element on right.
                int maxLeft = Math.max(left1, left2);
                int minRight = Math.min(right1, right2);

                return ((double) maxLeft + minRight) / 2.0;
            }

            // Too many elements selected from nums1.
            // Move cut1 towards the left.
            else if (left1 > right2) {
                high = cut1 - 1;
            }

            // Too few elements selected from nums1.
            // Move cut1 towards the right.
            else {
                low = cut1 + 1;
            }
        }

        // Given input arrays are sorted, a valid partition must exist.
        throw new IllegalArgumentException("Invalid input");
    }
}
