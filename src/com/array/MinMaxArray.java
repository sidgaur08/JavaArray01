package com.array;

public class MinMaxArray {

    public static void main(String [] args){

        int [] arr= {10,5,20,8,2};

        //step 1: Assume first element as min and max

        int min= arr[0];
        int max= arr[0];

        //Step 2: Traverse array
        for (int i=1; i< arr.length;i++){
            //Step 3: Compare for max

            if (arr[i] > max){
                max = arr[i];
            }

            //Step 4: Compare for min
            if (arr[i]< min){
                min= arr[i];
            }

        }
        //Step 5: Print result
        System.out.println("Minimum Element: "+ min);
        System.out.println("Maximum Element: "+ max);
    }
}
