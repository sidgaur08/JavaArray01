package com.array;

public class SecondLargestElement {

    public static void main(String[] args) {

        int [] arr= {16,8,23,4,19};

        if (arr.length < 2){
            System.out.println("Second largest element not possible");
            return;
        }

        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        for (int num: arr) {

            if(num > largest){
                secondLargest = largest;
                largest = num;
            } else if (num > secondLargest && num != largest) {
                secondLargest = num;


            }
        }


        if (secondLargest == Integer.MIN_VALUE){
            System.out.println("No second largest element found");

        }else{
            System.out.println("Second Largest Element: " + secondLargest);
        }
    }
}
