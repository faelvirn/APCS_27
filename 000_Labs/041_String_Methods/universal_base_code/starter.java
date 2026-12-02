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
		System.out.println("What is your full name?");
		String name = input.nextLine();
		String lastName = name.substring(name.indexOf(" ")+1);
		System.out.println(lastName);
	}
}
