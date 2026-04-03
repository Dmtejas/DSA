package com.tejas;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Main {
    //FIND THE LARGEST ELEMENT IN A GIVEN ARRAY
    public static int largestElement(int[] nums) {
        Arrays.sort(nums);
        return nums[nums.length - 1];
    }

    //FIND THE SECOND LARGEST ELEMENT IN A GIVEN ARRAY
    public static int secondLargestElement(int[] nums) {
        Arrays.sort(nums);
        return nums[nums.length - 2];
    }

    //CHECK IF THE GIVEN ARRAY IS SORTED OR NOT II
    public static boolean isSorted(int[] nums) {
        for(int i=0;i<nums.length - 1;i++) {
            if(nums[i] > nums[i+1]) {
                return false;
            }
        }

        return true;
    }

    //REMOVE THE DUPLICATES FROM AN ARRAY AND MAINTAIN THE RELATIVE ORDER
    public static int[] removeDuplicate(int[] nums) {
        List<Integer> list = new ArrayList<>();
        for(int i=0;i<nums.length;i++) {
            if(!list.contains(nums[i])) {
                list.add(nums[i]);
            }
        }

        for(int i=0;i<list.size();i++) {
            nums[i] = list.get(i);
        }

        return nums;
    }


    //@DESC :- LEFT ROTATING THE ARRAY BY ONE POSITION
    public static int[] leftRotateArray(int[] nums) {


        //Handling the edge case for array size less than or equal to 1
        if(nums.length <= 1) {
            return nums;
        }

        int firstElement = nums[0];
        for(int i=1;i<nums.length;i++) {
            nums[i-1] = nums[i];
        }

        nums[nums.length - 1] = firstElement;

        return nums;
    }

    public static void main(String[] args) {

//        //LARGEST ELEMENT IN AN ARRAY
//        int[] nums = { 10, 2, 3, -90, 4, 56, 87};
//        System.out.println("The Largest Element from a given array : " + largestElement(nums));

        //SECOND LARGEST ELEMENT IN AN ARRAY
//        int[] nums = { 10, 2, 3, -90, 4, 56, 87};
//        System.out.println("The Second Largest Element from a given array : " + secondLargestElement(nums));

//        //CHECK IF THE ARRAY IS SORTED
//        int[] nums = { 1, 2, 3, 4, 5, 6};
//        System.out.println(isSorted(nums));

//        //REMOVE THE DUPLICATES
//        int[] nums = { 10, 2, 3, 3, 10, 4, 3, -90, 4, 56, 87};
//        int[] res = removeDuplicate(nums);
//        for(int n : res) {
//            System.out.print(n + " ");
//        }

        //ROTATING THE ARRAY BY ONE
        int[] nums = { -1, 0, 3, 6};
        int[] res = leftRotateArray(nums);
        for(int n : res) {
            System.out.print(n + " ");
        }
    }
}