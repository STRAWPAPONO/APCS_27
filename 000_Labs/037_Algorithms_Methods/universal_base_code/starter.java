/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		int [] arr2 = new int[100];
		for(int i = 0; i < arr2.length; i++){
			arr2[i] = (int)((Math.random()*100)+1);
		}
		toStringArray(arr2);
		int average = getArrayAverage(arr2);
		int max = getArrayMax(arr2);
		int min = getArrayMin(arr2);
		System.out.println("The average of the numbers was "+average);
		System.out.println("The maximum of the numbers was "+max);
		System.out.println("The minimum of the numbers was "+min);


		
	}

	
	public static void toStringArray(int [] arr){
		for(int i = 0; i<arr.length; i++){
			System.out.print(arr[i]+" ");
		}
		System.out.println();
	}
	public static int getArrayAverage(int [] arr1){
		int total = 0;
		for(int i = 0; i<arr1.length; i++){
			total += arr1[i];
		}
		return total/arr1.length;
	}
	public static int getArrayMax(int [] arr){
		int max = arr[0];
		for(int i = 0; i<arr.length; i++){
			max = Math.max(max, arr[i]);
		}
		return max;
	}
	public static int getArrayMin(int [] arr){
		int min = arr[0];
		for(int i = 0; i<arr.length; i++){
			min = Math.min(min, arr[i]);
		}
		return min;
	}
}
