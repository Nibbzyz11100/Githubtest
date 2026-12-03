package org.example;


import java.util.Arrays;
import java.util.Random;

public class Main {
    public static double[] generateArray() {
        double[] nums = new double[10];
        Random randy = new Random();
        for (int i = 0; i < 10; i++) {
            nums[i] = randy.nextInt(0,10);
        }
        return nums;
    }

    public static double[] smoothen(double[] nums) {
        double[] newNums = new double[10];
        newNums[9] = (nums[9] + nums[0]) / 2;
        for (int i = 0; i < 9; i++) {
            newNums[i] = (nums[i] + nums[i+1]) /2;
        }
        return newNums;
    }

    public static void displayArray(double[] array) {
        String[] dispNums = new String[10];
        for (int i = 0; i < 10; i++) {
            dispNums[i] = String.format("%.3f",array[i]);
        }
        System.out.println(Arrays.toString(dispNums));
    }

    public static boolean settled(double[] nums) {
        double sum = 0;
        for (double num:nums) {
            sum += num;
        }
        double average = sum/10;
        String avgDisp = String.format("%.3f", average);
        for (double num:nums) {
            String numDisp = String.format("%.3f", num);

            if (!avgDisp.equals(numDisp)) {
                return false;
            }
        }
        return true;

    }

    static void main() {
        double[] nums = generateArray();
        int i = 0;
        while (!settled(nums)) {
            i++;
            nums = smoothen(nums);
            displayArray(nums);

        }
        System.out.printf("settled after %d applications", i);
    }
}
