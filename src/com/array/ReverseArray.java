package com.array;

public class ReverseArray {

    public static void main(String[] args) {

        int [] arr = {1,2,3,4,5};

        int left = 0;
        int right= arr.length-1;

        while(left < right){
            //swap
            int temp = arr[left];
            arr [left] = arr[right];
            arr [right]= temp;

            left ++;
            right --;
        }

        //Print reverse array

        System.out.println("Reverse Array: ");
        for(int num : arr){
            System.out.println(num + " ");
        }
    }
}
