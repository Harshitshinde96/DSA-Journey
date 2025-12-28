// Leetcode 42
public class TrappedRainwater_42 {
  public static int calculateTrappedRainwater(int height[]) {
    int n = height.length;

    // calculate left max boundry -- array
    int leftMax[] = new int[n];
    leftMax[0] = height[0];
    for (int i = 1; i < n; i++) {
      leftMax[i] = Math.max(height[i], leftMax[i - 1]);
    }

    // calculate right max boundry -- array
    int rightMax[] = new int[n];
    rightMax[n - 1] = height[n - 1];

    // start from (n-2) bcz (n-1) index is alredy filled in above line
    for (int i = n - 2; i >= 0; i--) {
      rightMax[i] = Math.max(height[i], rightMax[i + 1]);
    }

    int trappedWater = 0;
    // loop
    for (int i = 0; i < n; i++) {
      // waterLevel= min(leftmax boudry, rightmax boundry)
      int waterLevel = Math.min(leftMax[i], rightMax[i]);

      // trappedWater += (waterLevel - height[i]) * width (do * width if it's given in question in
      // this case it is not given so we skipped it and wrote rest of the formula)
      trappedWater += waterLevel - height[i];
    }

    return trappedWater;
  }

  public static void main(String[] args) {
    // height is the height given of the pillers its array of those heights
    int height[] = {4, 2, 0, 6, 3, 2, 5};
    int trappedWater = calculateTrappedRainwater(height);
    System.out.println("Volume of trapped water is: " + trappedWater);
  }
}

// We do (n-1) because we want to start accessing the array from the very end.
// We must use (n-1) and not just 'n' because array indexing is zero-based
// (the first item is index 0). The `height.length` or `numbers.length`
// function gives the total *count* of elements (n), which causes that
// one-off difference we bridge using `n-1` to correctly access the final element's index.
