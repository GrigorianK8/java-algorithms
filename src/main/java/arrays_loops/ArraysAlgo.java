package main.java.arrays_loops;

import main.java.exceptions.IncorrectInputException;

public class ArraysAlgo {

    public static int sumArray(int[] nums) {
        if (nums == null || nums.length == 0) {
            throw new IncorrectInputException("wrong data!");
        }

        int sum = 0;

        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
        }
        return sum;
    }

    public static int findMax(int[] nums) {
        if (nums == null || nums.length == 0) {
            throw new IncorrectInputException("wrong data!");
        }

        int max = nums[0];

        for (int i = 1; i < nums.length; i++) {
            if (nums[i] > max) {
                max = nums[i];
            }
        }
        return max;
    }

    public static int countOccurrences(int[] nums, int target) {
        if (nums == null || nums.length == 0) {
            throw new IncorrectInputException("wrong data!");
        }

        int count = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == target) {
                count++;
            }
        }
        return count;
    }

    public static void reverseArray(int[] nums) {
        if (nums == null || nums.length == 0) {
            throw new IncorrectInputException("wrong data!");
        }

        int index = 0;
        for (int i = nums.length - 1; i > nums.length / 2; i--) {
            int temp = nums[index];
            nums[index] = nums[i];
            nums[i] = temp;
            index++;
        }
    }

    public static int findMin(int[] nums) {
        if (nums == null || nums.length == 0) {
            throw new IncorrectInputException("wrong data!");
        }

        int min = nums[0];

        for (int i = 1; i < nums.length; i++) {
            if (nums[i] < min) {
                min = nums[i];
            }
        }
        return min;
    }
}
