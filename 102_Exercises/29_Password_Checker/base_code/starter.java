import java.util.*;
import java.io.*;

class starter {
	public static void main(String args[]) throws Exception {
		//Creating File instance to reference text file in Java
        File text = new File("./passwords.txt");			// This file must be in the same folder as your java/class files.
     
        //Creating Scanner instance to read File in Java
        Scanner numLines = new Scanner(text);			// Scanner for counting number of lines
        Scanner sc = new Scanner(text);					// New Scanner for taking in the lines.
     
	 	// Count number of lines in text file.
		int count = 0; 
        while(numLines.hasNextLine()){		//Checks if there's a nextLine, breaks if none found.
			numLines.nextLine();
            count++;
        }  
		
		String [] passwords = new String[count];		// This is the array you will be using.

        //Reading each line of the file using Scanner class
		int m = 0;
        while(sc.hasNextLine()){		//Checks if there's a nextLine, breaks if none found.
            String line = sc.nextLine();
            passwords[m] = line;
			m++;
        }  

		/* ----------------------------------------------------------------------------------------- */
		// Start here, use the array passwords
        int[] strength = new int[1000000];
        String[] symbols = {"!", "@", "#", "$", "%", "^", "&", "*"};
        for(int i = 0; i < passwords.length; i++){
            if(passwords[i].length() >= 8){
                strength[i]++;
            }
            for(int j = 0; j < symbols.length; j++){
                if(passwords[i].indexOf(symbols[j]) > -1){
                    strength[i]++;
                    break;
                }
            }
            if(strength[i] == 2){
                strength[i] = 3;
            }
        }
        int baby = 0;
        int weak = 0;
        int strong = 0;
        for(int i = 0; i < strength.length; i++){
            if(strength[i] == 0){
                baby++;
            }
            if(strength[i] == 1){
                weak++;
            }
            if(strength[i] == 3){
                strong++;
            }
        }
        System.out.println("Weak: " + baby + " passwords");
        System.out.println("Medium: " + weak + " passwords");
        System.out.println("Strong: " + strong + " passwords");
	}
}
