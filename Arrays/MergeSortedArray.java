package Arrays;

public class MergeSortedArray {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int len = m + n;
        int gap = (len / 2) + (len % 2);

        while (gap > 0) {
            int left = 0;
            int right = left + gap;

            while (right < len) {
                // arr1 and arr2
                if (left < m && right >= m) {
                    swapIfGreater(nums1, nums2, left, right - m);
                }
                // arr2 and arr2
                else if (left >= m) {
                    swapIfGreater(nums2, nums2, left - m, right - m);
                }
                // arr1 and arr1
                else {
                    swapIfGreater(nums1, nums1, left, right);
                }

                left++;
                right++;
            }

            if (gap == 1)
                break;
            else
                gap = (gap / 2) + (gap % 2);
        }

        for (int i = 0; i < n; i++)
            nums1[m + i] = nums2[i];
    }

    private void swapIfGreater(int[] nums1, int[] nums2, int ind1, int ind2) {
        if (nums1[ind1] > nums2[ind2]) {
            swap(nums1, nums2, ind1, ind2);
        }
    }

    private void swap(int[] nums1, int[] nums2, int ind1, int ind2) {
        int temp = nums1[ind1];
        nums1[ind1] = nums2[ind2];
        nums2[ind2] = temp;
    }
}
