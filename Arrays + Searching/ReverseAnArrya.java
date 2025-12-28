public class ReverseAnArrya {

  public static void reverse(int numbers[]) {
    int first = 0, last = numbers.length - 1;

    while (first < last) {

      int temp = numbers[last];
      numbers[last] = numbers[first];
      numbers[first] = temp;

      first++;
      last--;
    }
  }

  public static void main(String[] args) {
    int numbers[] = {2, 4, 6, 8, 10, 12, 14, 16};

    reverse(numbers);

    for (int i = 0; i < numbers.length; i++) {
      System.err.println(numbers[i] + " ");
    }
    System.err.println();
  }
}
