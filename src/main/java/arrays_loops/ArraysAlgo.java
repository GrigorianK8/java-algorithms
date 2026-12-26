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
}
