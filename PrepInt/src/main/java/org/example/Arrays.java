package org.example;

import java.util.HashMap;
import java.util.List;

public class Arrays {


    public static void main(String[] args) {
        
        // Count Digit
//        countReverseDigit();

        // reverse array 2
        int[] arr = {1,2,3,4};
        reverseanArray2(arr);
        int[] brr = {4,3,2,1};
        reverseAnArray(brr,0,arr.length-1);

        //occurence of array
        occurrenceInAnArray( new int[] {1,2,3,4,4,5},4);

        reverseString();

    }


    public static void printFullPattern() {
        int  n = 5;
//        int space = 2*(n-1);
        int outerspace = 0;
        int innerspace = n;

        for (int i = 0; i < n; i++) {
            for(int j=n; j >i; j--) {
                System.out.print("*");

            }

            //space
            for (int k = 0; k < outerspace;k++) {
                System.out.print(" ");
            }

            for(int j=n; j >i; j--) {
                System.out.print("*");

            }

            outerspace=outerspace+2;
            System.out.println();
        }



        //lower first half
        int outerspace2 = 2*(n-1);
        for (int i = 0; i < n; i++) {
            for(int j=0; j <=i; j++) {
                System.out.print("*");

            }
            //space
            for (int k = outerspace2; k > 0;k--) {
                System.out.print(" ");
            }

            for(int j=0; j <=i; j++) {
                System.out.print("*");

            }

            outerspace2=outerspace2-2;


            System.out.println();
        }




    }

    public static void countReverseDigit() {
        int n=12345;
        int tot = 0;
        int c = 0;
        while (n>0){
            int val = n%10;
            n=n/10;
            tot= (tot*10) + val;
            c=c+1;

        }
        System.out.println(tot);
        System.out.println(c);
    }

    //Find GCD of the two numbers bruteForce:
    public static void gcdOfTwoNumbers() {
        int a=8;
        int b=8;
        int gcd=0;
        int remainder=0;

        for(int i=Math.min(a,b);i>=1;i--) {
            int val1= a%i;
            int val2= b%i;
            System.out.println(i);
            if((val1==0)&&(val2==0)) {
                remainder =i;
                break;
            }
        }
        System.out.println(remainder);
    }

    //Find GCD of the two numbers optimal:
    public static void gcdOfTwoNumbersOptimal() {
        //The Euclidean Algorithm is a method for finding the greatest common divisor of two numbers. It operates on the principle that the GCD of two numbers remains the same even if the smaller number is subtracted from the larger number.
        /*
        Eg, n1 = 20, n2 = 15:

        gcd(20, 15) = gcd(20-15, 15) = gcd(5, 15)

        gcd(5, 15) = gcd(15-5, 5) = gcd(10, 5)

        gcd(10, 5) = gcd(10-5, 5) = gcd(5, 5)

        gcd(5, 5) = gcd(5-5, 5) = gcd(0, 5)

        Hence, return 5 as the gcd
         */
        int  a= 30;
        int b = 20;
        while(a > 0 && b > 0) {
            // If a is greater than b,
            // subtract b from a and update a
            if(a > b) {
                // Update a to the remainder
                // of a divided by b
                a = a % b;
            }
            // If b is greater than or equal
            // to a, subtract a from b and update b
            else {
                // Update b to the remainder
                // of b divided by a
                b = b % a;
            }
        }
        // Check if a becomes 0,
        // if so, return b as the GCD
        if(a == 0) {
            System.out.println(b);
        }
        else {
            System.out.println(a);
        }
        // If a is not 0,
        // return a as the GCD


    }

    // Armstrong number -
    /*
    Example 1:
    Input:N = 153
    Output:True
    Explanation: 13+53+33 = 1 + 125 + 27 = 153
     */
    public static void armstrongNumber() {
        int N = 123;
        int or = 123;
        int pow = (int) (Math.log10(N) + 1);
        int res =0;
        while (N>0){
            res = res + (int) Math.pow(N%10, pow);
            N = N/10;
            System.out.println("value of res :" + res + "res" + or);

        }
        if(res == or) {
            System.out.println("true");
        } else {
            System.out.println("false");
        }

    }

    // ################################## Recursion ###########################################

    public static void recursion01(int n1, int n2) {
        if(n1>n2) {
            return;
        }
        System.out.println(n1);
        recursion01(n1+1, n2);
    }

    //sum of first n numbers using recursion
    public static void sumOfN_numbers(int n, int temp) {
        if(n<1) {
            System.out.println(temp);
            return;
        }
        sumOfN_numbers(n-1,temp +n);

    }

    // factorial
    public static int factorial(int n) {
        if(n<1) {
            return 1;
        }
        return n * factorial(n-1);
    }

    //reverse an array
    public static void reverseAnArray( int[] arr, int start, int end) {
        if(start<end)   {
            int a = arr[start];
            arr[start] = arr[end];
            arr[end] = a;
            reverseAnArray(arr,start+1,end-1);
        } else {
            for(int i=0;i<=arr.length-1;i++) {
                System.out.print(arr[i]);
            }
        }

    }

    //reverse an array example 2
    public static void reverseanArray2(int[] arr){
        if(arr.length==1) {
            System.out.println(arr[0]);
        }
        else {

            int start = 0;
            int end = arr.length-1;

            while(start<end) {
                int tempi = arr[end];
                arr[end] = arr[start];
                arr[start] = tempi;
                start+=1;
                end-=1;
            }
            for(int i = 0 ;i<arr.length;i++) {
                System.out.print(arr[i]);
            }
            System.out.println();

        }
    }

    //Fibonacci numbers

    public static int fibonacci(int N) {
        // Base Condition.
        if(N <= 1){

            return 1;
        }

        // Problem broken down into 2 functional calls
        // and their results combined and returned.
        int last = fibonacci(N-1);
        int slast = fibonacci(N-2);
        System.out.println(last+slast);

        return last + slast;

    }


    //################################## Hashing ###############################
    //Find the count of occurrence of char in a given string
    /*
        String a  = "abcde";
        create an array , where index 0,1,2,3 can be represented with alphabets using char - 'a', because ASCII value of a-a is 0, b-a =1, c-a=2 etc...
        Number Hashing 10^7 is max we can save under main, and 10^9 is as global declaration
     */
    public static void charOccurrence(char a, String word) {
        // crete a hashmap
        int[] hash = new int[26];

        //loop through and add count
        for(char c : word.toCharArray()) {
            hash[c-'a'] = hash[c-'a'] + 1; // if capital [c-'A']
        }
        System.out.println(hash[a-'a']);
        // search for the element
    }

    public static void occurrenceInAnArray(int arr[],int val) {
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i : arr) {
            if(map.containsKey(i)) {
                map.put(i, map.get(i)+1);
            } else {
                map.put(i, 1);
            }
        }
        System.out.println(map.get(val));

    }


    // ############################### Sorting Algorithms #############################################
    public static void selectionSort(int arr[]) {
        for(int i=0;i<arr.length;i++) {
            for(int j = i;j<arr.length;j++) {
                if(arr[j]<arr[i]) {
                    int temp = arr[i];
                    arr[i]=arr[j];
                    arr[j]=temp;
                }
            }
        }
        for(int i=0;i<arr.length;i++) {
            System.out.print(arr[i]);
        }
    }
    // bubble sort
    public static void bubbleSort(int arr[]) {
        for(int i=arr.length-1;i>=0;i--) {
            int swap = 0;
            for(int j = 0;j<=i-1;j++) {
                if(arr[j]>arr[j+1]) {
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                    swap = 1;
                }

            }
            if(swap==0) {
                break;
            }

        }
        for(int i=0;i<arr.length;i++) {
            System.out.print(arr[i]);
        }
    }

    // find second largest in an array
    public static void getSecondLargest(List<Integer> list) {
        int small = Integer.MAX_VALUE;
        int second_small = Integer.MAX_VALUE;   

        for(int i =0;i<list.size();i++) {
            if(list.get(i)<small) {
                second_small = small;
                small = list.get(i);
            } else if (list.get(i)<second_small && list.get(i)!=small) {
                second_small = list.get(i);
            }
        }
        System.out.println(small);
        System.out.println(second_small);

    }

    //check if array is sorted
    public static void arrayIsSortedOrNot() {
        int[] array = new int[]{1,2,3,7,6,8};
        for(int i=1;i<array.length;i++) {
            if(array[i]==array[i-1]) {
                System.out.println("Array is not sorted");
                return;
            }
        }
        System.out.println("Array is sorted");
    }


    public static boolean BinarySearch(int arr[],int target, int low, int high) {
        if(low>high) return false;

        int mid = (low+high)/2;
        if(arr[mid]==target) return true;
        if(target>arr[mid]) {
            return BinarySearch(arr, target, mid+1, high);
        }
        else {
            return BinarySearch(arr, target, low, mid-1);
        }
    }

    public static int[] reverse(int arr[]) {
        int [] array1 = new int[arr.length];
        for (int i=0;i<array1.length;i++) {
           array1[i] = arr[arr.length-i-1];
        }
        return array1;
    }



    public static void sort(int[] arr, int lowerOIndex, int higherIndex) {
        if(lowerOIndex<higherIndex) {
            int pivotIndex = partition(arr,lowerOIndex, higherIndex);
            sort(arr,lowerOIndex,pivotIndex-1);
            sort(arr,pivotIndex+1,higherIndex);
        }
    }

    private static int partition(int[] arr, int low, int high) {

        int pivot = arr[high];
        int i = low-1;

        for(int j = low;j<high;j++) {
            if(arr[j]<pivot) {
                i++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        i++;
        int temp = arr[i];
        arr[i] = pivot;
        arr[high] = temp;
        return i;
    }




    private static void printArray(int[] arr) {
        for (int element : arr) {
            System.out.print(element + " ");
        }
        System.out.println();
    }

    public static int removeDuplicates(int[] nums) {
        HashMap<Integer,Integer> map = new HashMap<Integer,Integer>();
        int[] arr = new int[nums.length];
        int j=0;
        for(int i = 0;i<nums.length;i++) {
            if(!map.containsValue(nums[i])) {
                map.put(i,nums[i]);
                arr[j]=nums[i];
                j++;
            }
        }
        for(int k : arr) {
            System.out.println(k + ",");
        }
        return map.size();
    }

    public static void reverseString() {

        String s = "eye" ;
        StringBuilder builder = new StringBuilder("hi");
        System.out.println(builder.toString());
        for(char a : s.toCharArray()) {
            System.out.println(a);
        }

        for(int i = s.length()-1;i>=0;i--) {
            builder.append(s.charAt(i));
        }
        System.out.println(builder.toString());
        if(s.contentEquals(builder)){
            System.out.println("string reverse is true");
        }

    }

    /**
     * Quick sort
     */
    public void quicksort(int[] arr, int low, int high) {
        int pivot = partition(arr, low, high);
        quicksort(arr,low,pivot-1);
        quicksort(arr, low+1,pivot);
    }

    private int partitionQuicksort(int[] arr, int low, int high) {
        int pi = arr[high];
        int i = low-1;

        for(int j = low;j<high;j++) {
            if(arr[i]<pi) {
                i++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        int temp = arr[i+1];
        arr[i+1] = arr[high];
        arr[high] = temp;

        return i+1;

    }

}
