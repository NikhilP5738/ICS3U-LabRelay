//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static double calculateAverage(int[] array) {
        int sum = 0;
        for (int i = 0; i < array.length; i++) {
            sum += array[i];
        }
        return (double) sum / array.length;
    }
    public static double findHighest(int[] array) {
        int max = array[0];
        for (int i = 0; i < array.length; i++) {
            if (array[i] > max) {
                max = array[i];
            }
        }
        return max;
    }
    public static double findLowest(int[] array) {
        int min = array[0];
        for (int i = 0; i < array.length; i++) {
            if (array[i] < min) {
                min = array[i];
            }
        }
        return min;
    }
    public static int countPasses(int[] array) {
        int count = 0;
        for (int mark: array) {
            if (mark >= 50) {
                count++;
            }
        }
        return count;
    }
    public static int countAboveAverage(int[] array, double average) {
        int count = 0;
        for (int mark: array) {
            if (average >= average) {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        int [] marks = {72, 88, 90, 54, 67, 81, 95, 60, 73, 84};
        double averageMark = calculateAverage(marks);
        double highest = findHighest(marks);
        int passes = countPasses(marks);
        int aboveAverageCount = countAboveAverage(marks, averageMark);

        System.out.println("Average Mark: " + averageMark);
        System.out.println("Highest Mark: " + highest);
        System.out.println("Passes: " + passes);
        System.out.println("Above Average Count: " + aboveAverageCount);

    }
}
