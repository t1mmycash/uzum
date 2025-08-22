package two_sum;

import java.util.Scanner;

public class TwoSum {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите отсортированный массив через пробел:");
        String[] input = scanner.nextLine().split(" ");
        int[] numbers = new int[input.length];
        for (int i = 0; i < input.length; i++) {
            numbers[i] = Integer.parseInt(input[i]);
        }

        System.out.println("Введите целевую сумму:");
        int target = scanner.nextInt();

        int leftIndex = 0;
        int rightIndex = numbers.length -1;
        boolean isFound = false;

        while(leftIndex < rightIndex) {
            int sum = numbers[leftIndex] + numbers[rightIndex];

            if(sum == target) {
                System.out.println(numbers[leftIndex] + "+" + numbers[rightIndex] + " = " + target );
                isFound = true;
                break;
            } else if (sum < target) {
                leftIndex ++;
            } else {
                rightIndex --;
            }
        }

        if (!isFound) {
            System.out.println("Таких комбинаций нет");
        }
    }
}
