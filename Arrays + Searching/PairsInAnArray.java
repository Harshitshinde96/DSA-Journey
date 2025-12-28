public class PairsInAnArray {

  public static void printPairs(int numbers[]) {
    int tp = 0;
    for (int i = 0; i < numbers.length; i++) {
      int curr = numbers[i]; // 2,4,6,8
      for (int j = i + 1; j < numbers.length; j++) {
        System.out.print("(" + curr + "," + numbers[j] + ")");
        tp++;
      }
      System.out.println();
    }

    System.out.print("Total number of pairs: " + tp);
  }

  public static void main(String args[]) {
    int numbers[] = {2, 4, 6, 8, 10, 12, 14, 16};
    printPairs(numbers);
  }
}
