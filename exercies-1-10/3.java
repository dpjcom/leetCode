/*
 * Median of Two Sorted Arrays
 * Given two sorted arrays nums1 and nums2 of size m and n respectively, return
 * the median of the two sorted arrays.
 * 
 * The overall run time complexity should be O(log (m+n)).
 * 
 * 
 * 
 * Example 1:
 * 
 * Input: nums1 = [1,3], nums2 = [2]
 * Output: 2.00000
 * Explanation: merged array = [1,2,3] and median is 2.
 * Example 2:
 * 
 * Input: nums1 = [1,2], nums2 = [3,4]
 * Output: 2.50000
 * Explanation: merged array = [1,2,3,4] and median is (2 + 3) / 2 = 2.5.
 * 
 * 
 * Constraints:
 * 
 * nums1.length == m
 * nums2.length == n
 * 0 <= m <= 1000
 * 0 <= n <= 1000
 * 1 <= m + n <= 2000
 * -106 <= nums1[i], nums2[i] <= 106
 */

import java.util.Arrays;

class Exercies3 {
  public double findMedianSortedArrays(int[] nums1, int[] nums2) {
    int[] numbers;

    if (nums1 == null) {
      numbers = nums2;
    } else if (nums2 == null) {
      numbers = nums1;
    } else {
      numbers = java.util.stream.IntStream.concat(
          Arrays.stream(nums1),
          Arrays.stream(nums2)).toArray();
    }

    Arrays.sort(numbers);

    System.out.println(Arrays.toString(numbers));

    double result = 0;

    if (numbers.length == 1) {
      result = numbers[0];
    } else if (numbers.length == 2) {
      result = numbers[0] + numbers[1];
      result = result / 2;
    } else if (numbers.length % 2 != 0) {
      result = numbers[numbers.length / 2];
    } else if (numbers.length % 2 == 0) {
      result = (numbers[numbers.length / 2 - 1] + numbers[numbers.length / 2]);
      result = result / 2;
    }

    return result;
  }

  public static void main(String[] args) {
    Exercies3 sol = new Exercies3();

    System.out.println(sol.findMedianSortedArrays(new int[] {}, new int[] { 2, 3 }));

    System.out.println(sol.findMedianSortedArrays(new int[] { 1, 2 }, new int[] { 3, 4 }));
  }

}