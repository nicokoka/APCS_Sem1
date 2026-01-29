/*
 * Author:
 * Date:
 */

public class starter {

    public static void main(String[] args) {
        // 1. Create a 2D array of integers (3x3)
        int[][] numbers = {
            {5, 10, 15},
            {20, 25, 30},
            {35, 40, 45}
        };

        printRows(numbers);
        findAverage(numbers);
    }

    public static void printRows(int[][] numbers) {
        for (int row = 0; row < numbers.length; row++) {
            System.out.print("Row " + row + ": ");
            for (int col = 0; col < numbers[row].length; col++) {
                System.out.print(numbers[row][col] + " ");
            }
            System.out.println();
        }
    }

    public static void findAverage(int[][] numbers) {
        int total = 0;
        int count = 0;

        for (int row = 0; row < numbers.length; row++) {
            for (int col = 0; col < numbers[row].length; col++) {
                total += numbers[row][col];
                count++;
            }
        }

        double average = (double) total / count;
        System.out.println("Average of all elements: " + average);
    }
}