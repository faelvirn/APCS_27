/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static int getMax(int[] array1){
		int max = 0;
		for(int i = 0;i < array1.length; i++){
			if(array1[i] > max){
				max = array1[i];
			}
		}
		return max;
	}
	public static int getMin(int[] array1){
		int min = 1000000000;
		for(int i = 0;i < array1.length; i++){
			if(array1[i] < min){
				min = array1[i];
			}
		}
		return min;
	}
	public static double getAverage(int[] array1){
		int count = 0;
		for(int i = 0; i < array1.length; i++){
			count += array1[i];
		}
		double average = count/array1.length;
		return average;
	}

	public static String[] toString(int[] array1){
		String[] stringV = new String[array1.length];
		for(int i = 0; i < array1.length; i++){
			stringV[i] = array1[i] + " ";
		}
		return stringV;
	}

	public static void main(String args[]) {
		int[] array = new int[(int) ((Math.random() * 151)+50)];
		int count = 0;
		for(int i = 0; i < array.length; i++){
			array[i] = (int) ((Math.random()*100)+1);
		}
		int max = getMax(array);
		int min = getMin(array);
		double average = getAverage(array);
		System.out.println("ELEMENTS: " + array.length);
		System.out.println("MIN: " + min);
		System.out.println("MAX: " + max);
		System.out.println("AVERAGE: " + average);
		String[] newString = toString(array);
	}
}
