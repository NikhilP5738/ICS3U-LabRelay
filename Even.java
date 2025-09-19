//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static int maxContiguousEven(int [] array, int n) {
        int maxEven = 0;
        for (int i = 0; i < n; i++) {
            int currEven = 0;
            for (int j = i; j < n; j++) {
                if (array[j] % 2 == 0) {
                    currEven++;
                }
            }
            maxEven = Math.max(maxEven, currEven);
        }
        return maxEven;
    }

    public static void main(String[] args) {
        int[] array = {5, 8, 12, 7, 10, 3, 4, 6};
        int n = array.length;
        int maxEven = maxContiguousEven(array, n);
        System.out.println(maxEven);
    }
}
