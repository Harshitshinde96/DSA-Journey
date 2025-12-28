
// Leetcode 217
import java.util.HashSet;

public class containsDuplicate_217 {

  // Brute Force Approach (O(n^2))
  public static boolean containsDuplicate_BruteForce(int[] nums) {
    for (int i = 0; i < nums.length - 1; i++) {
      for (int j = i + 1; j < nums.length; j++) {
        if (nums[i] == nums[j]) {
          return true;
        }
      }
    }
    return false;
  }

  // Using HashSet Approach - O(n)
  public static boolean containsDuplicate_UsingHarshSet(int[] nums) {
    HashSet<Integer> set = new HashSet<>();
    for (int i = 0; i < nums.length; i++) {
      if (set.contains(nums[i])) {
        return true;
      } else {
        set.add(nums[i]);
      }
    }
    return false;
  }

  public static void main(String[] args) {
    int numbers[] = {1, 2, 3, 1};
    System.err.println(containsDuplicate_BruteForce(numbers));
  }
}