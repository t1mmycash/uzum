package two_pointers;

import java.util.Arrays;
import java.util.Scanner;

public class TwoPointers {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите отсортированный массив через пробел:");
        String[] input = scanner.nextLine().split(" ");
        int[] numbers = new int[input.length];
        for (int i = 0; i < input.length; i++) {
            numbers[i] = Integer.parseInt(input[i]);
        }

        int index = 0;
        for(int i = 1; i < numbers.length; i++) {
            if(numbers[index] != numbers[i]) {
                index++;
                numbers[index] = numbers[i];
            }
        }

        for (int i = index + 1; i < numbers.length; i++) {
            numbers[i] = 0;
        }

        System.out.println(Arrays.toString(numbers));
    }
}
