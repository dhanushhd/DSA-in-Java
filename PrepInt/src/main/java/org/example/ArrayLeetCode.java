package org.example;

import java.util.Arrays;


public class ArrayLeetCode {

    public static void main(String[] args){
//        maxProfit();
//        rearrangeArray();
//        longestConsecutive();
        rotate();

    }

    /**
     * Given an integer array nums, find the subarray with the largest sum, and return its sum.
     * Example 1:
     *
     * Input: nums = [-2,1,-3,4,-1,2,1,-5,4]
     * Output: 6
     * Explanation: The subarray [4,-1,2,1] has the largest sum 6.
     * Kadane's algorithm
    * */
    public static void maxSubArray() {
            int[] nums = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
            int start = 0; int end=0;int tempStart = 0;
            int sum= nums[0];int max= nums[0];
            for(int i=1;i<nums.length;i++) {
                if(nums[i]>sum+nums[i]) {
                    sum = nums[i];
                    tempStart = i;
                } else {
                    sum = sum+nums[i];
                }

                if(sum>max) {
                    max = sum;
                    end = i;
                    start = tempStart;
                }
            }
            //print array
        System.out.print("[");
        for(int j=start;j<=end;j++) {
            System.out.print(nums[j]); System.out.print(",");
        }
        System.out.print("]");
        System.out.println();
        //Print max sum
            System.out.println(max);
    }

    /**
     * You are given an array prices where prices[i] is the price of a given stock on the ith day.
     *
     * You want to maximize your profit by choosing a single day to buy one stock and choosing a different day in the future to sell that stock.
     *
     * Return the maximum profit you can achieve from this transaction. If you cannot achieve any profit, return 0.
     *
     *
     *
     * Example 1:
     *
     * Input: prices = [7,1,5,3,6,4]
     * Output: 5
     * Explanation: Buy on day 2 (price = 1) and sell on day 5 (price = 6), profit = 6-1 = 5.
     * Note that buying on day 2 and selling on day 1 is not allowed because you must buy before you sell.
     */
    public static void maxProfit (){
        int[] prices = {7,1,5,3,6,4};
        int minp = Integer.MAX_VALUE;
        int maxprice = 0;

        for(int p : prices) {
            if(p<minp) {
                minp = p;
            } else if(p-minp>maxprice) {
                maxprice = p-minp;
            }
        }
        System.out.println(maxprice);

    }

    /**
     * You are given a 0-indexed integer array nums of even length consisting of an equal number of positive and negative integers.
     *
     * You should return the array of nums such that the the array follows the given conditions:
     *
     * Every consecutive pair of integers have opposite signs.
     * For all integers with the same sign, the order in which they were present in nums is preserved.
     * The rearranged array begins with a positive integer.
     * Return the modified array after rearranging the elements to satisfy the aforementioned conditions.
     *
     *
     *
     * Example 1:
     *
     * Input: nums = [3,1,-2,-5,2,-4]
     * Output: [3,-2,1,-5,2,-4]
     * Explanation:
     * The positive integers in nums are [3,1,2]. The negative integers are [-2,-5,-4].
     * The only possible way to rearrange them such that they satisfy all conditions is [3,-2,1,-5,2,-4].
     * Other ways such as [1,-2,2,-5,3,-4], [3,1,2,-2,-5,-4], [-2,3,-5,1,-4,2] are incorrect because they do not satisfy one or more conditions.
     */
    public static void rearrangeArray() {
        int p=0;int n=1;
        int[] nums = {3,1,-2,-5,2,-4};
        int[] res = new int[nums.length];

        for(int i: nums) {
            if(i>0) {
                res[p] = i;
                p+=2;
            } else {
                res[n] = i;
                n+=2;
            }
        }
        for(int j: res) {
            System.out.print(j+",");
        }
    }

    /**
     * Given an unsorted array of integers nums, return the length of the longest consecutive elements sequence.
     *
     * You must write an algorithm that runs in O(n) time.
     * if duplcates are there then ignore it
     *
     *
     * Example 1:
     *
     * Input: nums = [100,4,200,1,3,2]
     * Output: 4
     * Explanation: The longest consecutive elements sequence is [1, 2, 3, 4]. Therefore its length is 4.
     * Example 2:
     *
     * Input: nums = [0,3,7,2,5,8,4,6,0,1]
     * Output: 9
     * Example 3:
     *
     * Input: nums = [1,0,1,2]
     * Output: 3
     */
    public static void longestConsecutive() {
        int[] nums = {0,3,7,2,5,8,4,6,0,1};
        Arrays.sort(nums);
        int count = 0;int prevcount = 0;
        for(int i=0;i<nums.length-1;i++) {
            if(((nums[i+1]-nums[i])==1) || ((nums[i+1]-nums[i])==-1)) { // validate consecutive number for both positive and negetive cases
                count++;
            } else if((nums[i+1]-nums[i])==0) { //if same number then ignore
                continue;
            } else {
                prevcount = Math.max(prevcount,count); //if continuous number set streak broke record last calculated count;
                count = 0;
            }
        }
        System.out.println("No Maximum consecutive integers is " + Math.max(count+1,prevcount+1));
    }

    /**
     * You are given an n x n 2D matrix representing an image, rotate the image by 90 degrees (clockwise).
     *
     * You have to rotate the image in-place, which means you have to modify the input 2D matrix directly. DO NOT allocate another 2D matrix and do the rotation.
     *
     *
     *
     * Example 1:
     *
     *
     * Input: matrix = [[1,2,3],[4,5,6],[7,8,9]]
     * Output: [[7,4,1],[8,5,2],[9,6,3]]
     * Example 2:
     *
     *
     * Input: matrix = [[5,1,9,11],[2,4,8,10],[13,3,6,7],[15,14,12,16]]
     * Output: [[15,13,2,5],[14,3,4,1],[12,6,8,9],[16,7,10,11]]
     *
     *
     * Constraints:
     *
     * n == matrix.length == matrix[i].length
     * 1 <= n <= 20
     * -1000 <= matrix[i][j] <= 1000
     *
     * Solution:
     * Transpose -> Reverse -> print
     */
    public static void rotate() {
        int[][] matrix = {{1,2,3},{4,5,6},{7,8,9}};
        int n = matrix.length;
        printMatrix(matrix);
        System.out.println("---------------------");
        transpose(matrix,n);
        printMatrix(matrix);
        System.out.println("---------rotated--------");
        for(int i=0;i<n;i++){
            reverese(matrix[i]);
        }
        printMatrix(matrix);

    }
    public static void transpose(int[][] matrix, int n) {
            for(int i =0;i<=n-2;i++) {
                for(int j = i+1; j<=n-1;j++) {
                    int temp = matrix [i][j];
                    matrix[i][j] = matrix [j][i];
                    matrix[j][i] = temp;
                }
            }
    }

    public static void printMatrix(int[][] matrix) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println(); // Move to the next line after each row
        }
    }

    public static void reverese(int[] arr) {
        int start = 0;
        int end = arr.length-1;

        while(start<end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            end--;
            start ++;
        }
    }


}
