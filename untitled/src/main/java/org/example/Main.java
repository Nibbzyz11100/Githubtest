package org.example;


import java.util.Arrays;
import java.util.Random;

public class Main {
    public static int[] generateArray() {
        int[] nums = new int[10];
        Random randy = new Random();
        for (int i = 0; i < 10; i++) {
            nums[i] = randy.nextInt(1,11);
        }
        return nums;
    }

    public static int[] smoothen(int[] nums) {
        int[] newNums = new int[10];
        newNums[9] = (nums[9] + nums[0]) / 2;
        for (int i = 0; i < 9; i++) {
            newNums[i] = (nums[i] + nums[i+1]) /2;
        }
        return newNums;
    }

    static void main() {
        int[] nums = generateArray();
        for (int i = 0; i < 10; i++) {
            System.out.println(Arrays.toString(nums));
            nums = smoothen(nums);
        }

    }
}
