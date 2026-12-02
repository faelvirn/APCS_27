/*
 *	Author:
 *  Date:
*/
import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		String[] tvChars = {
			"Walter White", "Jesse Pinkman", "Saul Goodman", "Rick Grimes",
			"Eleven", "Michael Scott", "Dwight Schrute", "Jim Halpert",
			"Leslie Knope", "Ron Swanson", "Ted Lasso", "BoJack Horseman",
			"Homer Simpson", "Bart Simpson", "Peter Griffin", "Stewie Griffin",
			"Sheldon Cooper", "Geralt (Netflix)", "Wednesday Addams", "Joe Goldberg"
		};

		System.out.println("---------------------------------------------");
		printArray(tvChars);
		System.out.println("---------------------------------------------");
		leftShift(tvChars);
		printArray(tvChars);
		System.out.println("---------------------------------------------");

		
		printArray(tvChars);
		System.out.println("---------------------------------------------");
		leftShift(tvChars, 5);
		printArray(tvChars);
		System.out.println("---------------------------------------------");
	}

	public static void printArray(String[] arr){
		for(int i = 0; i < arr.length; i++){
			if(i == arr.length-1){
				System.out.println(arr[i]);
			}
			else
			System.out.print(arr[i] + ", ");
		}
	}

	public static void leftShift(String [] arr){
		String last = arr[0];
		for(int i = 0; i < arr.length; i++){
			if(i+1 < arr.length){
				arr[i] = arr[i+1];
			}
			else{
				arr[i] = last;
			}
		}

	}

	public static void leftShift(String [] arr, int num){
		String [] saved = new String[num];
		for(int i = 0; i < num; i++){
			saved[i] = arr[i];
		}
		String last = arr[0];
		int j = 0;
		for(int i = 0; i < arr.length; i++){
			if(i+num < arr.length){
				arr[i] = arr[i+num];
			}
			else{
				arr[i] = saved[j];
				j++;
			}
		}
	}
}
