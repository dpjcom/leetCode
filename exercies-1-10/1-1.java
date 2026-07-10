/*
```text
/*
Variation of Exercise 1 – Return the Values Instead of the Indices

Given an array of integers `nums` and an integer `target`, return the two values whose sum is equal to `target`, instead of their indices.

This is a variation of the classic "Two Sum" problem. Unlike the original exercise, where you must return the positions (indices) of the two numbers, in this version you must return the numbers themselves.

You may assume that each input has exactly one valid pair, and you may not use the same element twice.

You can return the two values in any order.

Example 1:

Input: nums = [2,7,11,15], target = 9
Output: [2,7]
Explanation: Because 2 + 7 == 9, we return [2, 7].

Example 2:

Input: nums = [3,2,4], target = 6
Output: [2,4]

Example 3:

Input: nums = [3,3], target = 6
Output: [3,3]

*/

import java.util.Arrays;

class Exercies1plus {
  public int[] twoSum(int[] nums, int target) {
    int[] numersUsed = new int[nums.length];
    int numbersAdded = 0;
    int[] numers = nums;
    boolean reset = true;
    while (reset) {
      reset = false;
      for (int y = 0; y < numers.length; y++) {
        for (int x = 0; x < numers.length; x++) {
          int sum = numers[y] + numers[x];

          if (sum == target && x != y) {
            for (int e = 0; e < numersUsed.length; e++) {
              if (numersUsed[e] == 0) {
                numersUsed[numbersAdded++] = numers[y];

                if (numersUsed[e + 1] == 0) {
                  numersUsed[numbersAdded++] = numers[x];
                }

                int[] deleteNumbersList = new int[numers.length - 2];
                int count = 0;

                for (int i = 0; i < numers.length; i++) {
                  if (i != x && i != y) {
                    deleteNumbersList[count++] = numers[i];
                  }
                }

                numers = deleteNumbersList;
                reset = true;
                break;
              }
            }
            if (reset) {
              break;
            }
          }
        }
      }
    }
    return Arrays.copyOf(numersUsed, numbersAdded);
  }

  public static void main(String[] args) {
    Exercies1plus sol = new Exercies1plus();

    int[] result = sol.twoSum(new int[] { 2, 4, 24, 52, 3, 6, 8 }, 10);

    System.out.println(Arrays.toString(result));
  }
}