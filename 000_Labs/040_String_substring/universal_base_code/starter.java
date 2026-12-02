/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		Scanner input = new Scanner(System.in);
		System.out.println("Please enter a word");
		String word = input.nextLine();
		String[] letters = new String[word.length()];
		for(int i = 0; i < word.length(); i++){
			letters[i] = word.substring(i, i+1);
			System.out.print(letters[i] + " ");
		}
		System.out.println(" ");
		for(int i = 0; i < word.length(); i++){
			System.out.println(letters[i]);
		}
		
	}
}
