package org.example;


import java.util.Arrays;
import java.util.Random;

public class Main {
    public static double[] generateArray() {
        double[] nums = new double[100];
        Random randy = new Random();
        for (int i = 0; i < 100; i++) {
            nums[i] = randy.nextInt(0,10);
        }
        return nums;
    }

    public static double[] smoothen(double[] nums) {
        double[] newNums = new double[100];
        for (int i = 0; i < 100; i++) {
            newNums[i] = (nums[i] + nums[(i+1)%100]) /2;
        }
        return newNums;
    }

    public static void displayArray(double[] array) {
        String[] dispNums = new String[100];
        for (int i = 0; i < 100; i++) {
            dispNums[i] = String.format("%.3f",array[i]);
        }
        System.out.println(Arrays.toString(dispNums));
    }

    public static boolean settled(double[] nums) {
        double sum = 0;
        for (double num:nums) {
            sum += num;
        }
        for (int i = 0; i < 100; i++) {

            if (Math.abs((nums[i]-nums[(i+1)%100])) > 0.25) {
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
