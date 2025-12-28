// Leetcode 53
public class subarrayPrbs_53 {

  // Print the sub arrays
  public static void printSubarrays(int numbers[]) {
    int ts = 0;
    for (int i = 0; i < numbers.length; i++) {
      int start = i;
      for (int j = i; j < numbers.length; j++) {
        int end = j;
        for (int k = start; k <= end; k++) {
          System.err.print(numbers[k] + " "); // subarray
        }
        ts++;
        System.err.println();
      }
      System.err.println();
    }
    System.out.println("Total subarrays: " + ts);
  }

  // Max sub array (Brute Force Approach)
  public static void maxSubArraySum_BruteForce(int numbers[]) {
    int currSum = 0;
    int maxSum = Integer.MIN_VALUE;
    for (int i = 0; i < numbers.length; i++) {
      int start = i;
      for (int j = i; j < numbers.length; j++) {
        int end = j;
        currSum = 0;
        for (int k = start; k <= end; k++) {
          currSum += numbers[k];
        }
        System.err.println(
            "Current sum from " + (numbers[i]) + ": " + currSum); // Just for representation
        if (maxSum < currSum) {
          maxSum = currSum;
        }
      }
      System.err.println();
    }
    System.out.println("Maximum sum of subarray: " + maxSum); // Actual Maximum Sum
  }

  // Max sub array (Prefix Sum Approach)
  public static void maxSubArraySum_PrefixSum(int numbers[]) {
    int currSum = 0;
    int maxSum = Integer.MIN_VALUE;
    int prefix[] = new int[numbers.length];

    prefix[0] = numbers[0];
    for (int i = 1; i < numbers.length; i++) {
      prefix[i] = prefix[i - 1] + numbers[i]; // i-1 means previous index and i means current
      // sum of all previous calculated in prev index + current
    }

    for (int i = 0; i < numbers.length; i++) {
      int start = i;
      for (int j = i; j < numbers.length; j++) {
        int end = j;
        currSum = start == 0 ? prefix[end] : prefix[end] - prefix[start - 1];

        if (maxSum < currSum) {
          maxSum = currSum;
        }
      }
      // System.err.println();
    }
    System.out.println("Maximum sum of subarray: " + maxSum); // Actual Maximum Sum
  }

  //   Kadane's algorithm: (Most Important)
  // We move through the array while keeping a running sum.
  // Add each number to the running sum.
  // If the running sum ever becomes negative, drop it (reset to 0)
  // because a negative sum will only reduce the value of any future subarray.
  // While doing this, we keep track of the maximum sum we have seen so far.
  // This helps us find the maximum subarray sum efficiently.

  public static void kadanes_algo(int numbers[]) {
    int maxSum = Integer.MIN_VALUE;
    int currentSum = 0;

    int maxElement = Integer.MIN_VALUE; // track the largest single number (for all -ve numbers)

    for (int i = 0; i < numbers.length; i++) {
      currentSum = currentSum + numbers[i];

      if (currentSum < 0) {
        currentSum = 0;
      }
      maxSum = Math.max(currentSum, maxSum);
      maxElement = Math.max(maxElement, numbers[i]); // track max element (for all -ve numbers)
    }

    // If maxSum is 0 BUT all elements were negative → return maxElement  (for all -ve numbers)
    if (maxSum == 0) {
      maxSum = maxElement;
    }

    System.err.println("Our max subarray sum is: " + maxSum);
  }

  // Leetcode 53
  // Kadane's algo for all cases (no need for checking -ve values individually)
  public static void kadanes(int[] numbers) {
    // Start with the first element
    int currentSum = numbers[0];
    int maxSum = numbers[0];

    for (int i = 1; i < numbers.length; i++) {
      int x = numbers[i];

      // Either extend the current subarray or start a new one from x
      currentSum = Math.max(x, currentSum + x);

      // Update global maximum
      maxSum = Math.max(maxSum, currentSum);
    }

    System.out.println("Our max subarray sum is: " + maxSum);
  }

  public static void main(String[] args) {
    // int numbers[] = {2, 4, 6, 8, 10, 12};
    // printSubarrays(numbers);

    // int numbers[] = {1, -2, 6, -1, 3};
    // maxSubArraySum_BruteForce(numbers);

    // int numbers[] = {1, -2, 6, -1, 3};
    // maxSubArraySum_PrefixSum(numbers);

    // int numbers[] = {-2, -3, 4, -1, -2, 1, 5, -3};
    // Leetcode 53
    int numbers[] = {-2, -3, -1, -2, -3};
    // kadanes_algo(numbers);
    kadanes(numbers);
  }
}
