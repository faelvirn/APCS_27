/*
 *	Author:
 *  Date:
 * 	Collaborator(s): 
*/

import java.util.*;
import pkg.*;

class starter {
	public static void main(String args[]) {
        Scanner input = new Scanner(System.in);
        System.out.println("Please enter a difficulty level: 1, 2, or 3");
        int diff = input.nextInt();
        input.nextLine();

        /* 
            Basics of the game:
            - Given a set of words, the player must memorize the colors
            - After a 5 second delay, the player must type in each color one at a time on separate lines
            - At any point, if they type in an incorrect color, the game ends. The game will print out the correct colors.
            - If they get them all right, the game will continue and add one more word to the series.
            - The series changes every round.
        */

        //  Given the Colors class, use the following method calls to help this program.
        Colors.print("Test 1");         // This prints out the value given without a new line   
        Colors.println("Test 2");       // This prints out the value given then a new line
        Colors.print("Test 3", "BRIGHT_Red");       // 2 String parameters: Value, Color of text
        Colors.println("Test 4", "BRIGHT_Red");     // 2 String parameters: Value, Color of text WITH a new line after
        Colors.print("Test 5", "BRIGHT_Red", "BG_Blue");         // 3 String parameters: Value, Color of text, Color of background
        Colors.println("Test 6", "BRIGHT_Red", "BG_Blue");       // 3 String parameters: Value, Color of text, Color of background WITH a new line after
        // Notice: for the colors, you must concatenate "BRIGHT_" or "BG_" to the input parameter to get the bright or background versions of the colors.

        // Feel free to comment out the test code above when you start your assignment

        if(diff == 1){
            int round = 1;
            boolean continuing = true;
            while(continuing){
                System.out.println("----------------------------");
                String[] testColors = new String[round];
                for(int i = 0; i < round; i++){
                    testColors[i] = getColorWord();
                    System.out.println(testColors[i]);
                }
                System.out.println("----------------------------");
                System.out.println("Memorize the phrase above!");
                System.out.print("You have: ");
                delay(5);
                for(int i = 0; i < 10; i++){
                    System.out.println("");
                }
                System.out.println("Please enter the words you saw on separate lines!");
                String[] attempt = new String[round];
                int correct = 0;
                for(int i = 0; i < round; i++){
                    attempt[i] = input.nextLine();
                    if(attempt[i].equals(testColors[i])){
                        correct++;
                    }
                }
                if(correct == round){
                    System.out.println("You got it! Onto the next level!");
                    round++;
                }
                else{
                    continuing = false;
                    System.out.println("You got it wrong!");
                    System.out.print("WORDS ");
                    for(int i = 0; i < round; i++){
                        System.out.print(testColors[i] + " ");
                    }
                }
            }

        }
        else if(diff == 2){
            int round = 1;
            boolean continuing = true;
            while(continuing){
                System.out.println("----------------------------");
                String[] testColors = new String[round];
                String[] textColors = new String[round];
                for(int i = 0; i < round; i++){
                    testColors[i] = getColorWord();
                    textColors[i] = getColorWord();
                    Colors.print(testColors[i], "BRIGHT_"+textColors[i]);
                    System.out.println("");
                }
                System.out.println("----------------------------");
                System.out.println("Memorize the phrase above!");
                System.out.print("You have: ");
                delay(5);
                for(int i = 0; i < 10; i++){
                    System.out.println("");
                }
                int random = (int) ((Math.random() * 2)+1);
                if(random == 1){
                    System.out.println("Please enter the words you saw on separate lines!");
                }
                else{
                    System.out.println("Please enter the text colors you saw on separate lines!");
                }
                String[] attempt = new String[round];
                int correct = 0;
                for(int i = 0; i < round; i++){
                    attempt[i] = input.nextLine();
                    if(attempt[i].equals(testColors[i])){
                        if(random == 1)
                            correct++;
                    }
                    if(attempt[i].equals(textColors[i])){
                        if(random == 2)
                            correct++;
                    }
                }
                if(correct == round){
                    System.out.println("You got it! Onto the next level!");
                    round++;
                }
                else{
                    continuing = false;
                    System.out.println("You got it wrong!");
                    System.out.print("WORDS ");
                    for(int i = 0; i < round; i++){
                        System.out.print(testColors[i] + " ");
                    }
                    System.out.println("");
                    System.out.print("TEXT COLORS ");
                    for(int i = 0; i < round; i++){
                        System.out.print(testColors[i] + " ");
                    }
                    System.out.println("");
                }
        }
        }
        else if(diff == 3){
            int round = 1;
            boolean continuing = true;
            while(continuing){
                System.out.println("----------------------------");
                String[] testColors = new String[round];
                String[] textColors = new String[round];
                String[] backgroundColors = new String[round];
                for(int i = 0; i < round; i++){
                    testColors[i] = getColorWord();
                    textColors[i] = getColorWord();
                    backgroundColors[i] = getColorWord();
                    Colors.print(testColors[i], "BRIGHT_"+textColors[i], "BG_"+backgroundColors[i]);
                    System.out.println("");
                }
                System.out.println("----------------------------");
                System.out.println("Memorize the phrase above!");
                System.out.print("You have: ");
                delay(5);
                for(int i = 0; i < 10; i++){
                    System.out.println("");
                }
                int random = (int) ((Math.random() * 3)+1);
                if(random == 1){
                    System.out.println("Please enter the words you saw on separate lines!");
                }
                else if(random == 3){
                    System.out.println("Please enter the background colors you saw on seperate lines!");
                }
                else{
                    System.out.println("Please enter the text colors you saw on separate lines!");
                }
                String[] attempt = new String[round];
                int correct = 0;
                for(int i = 0; i < round; i++){
                    attempt[i] = input.nextLine();
                    if(attempt[i].equals(testColors[i])){
                        if(random == 1)
                            correct++;
                    }
                    if(attempt[i].equals(textColors[i])){
                        if(random == 2)
                            correct++;
                    }
                    if(attempt[i].equals(backgroundColors[i])){
                        if(random == 3)
                            correct++;
                    }
                }
                if(correct == round){
                    System.out.println("You got it! Onto the next level!");
                    round++;
                }
                else{
                    continuing = false;
                    System.out.println("You got it wrong!");
                    System.out.print("WORDS ");
                    for(int i = 0; i < round; i++){
                        System.out.print(testColors[i] + " ");
                    }
                    System.out.println("");
                    System.out.print("TEXT COLORS ");
                    for(int i = 0; i < round; i++){
                        System.out.print(testColors[i] + " ");
                    }
                    System.out.println("");
                    System.out.print("BACKGROUND COLORS ");
                    for(int i = 0; i < round; i++){
                        System.out.print(backgroundColors[i] + " ");
                    }
                    System.out.println("");
                }
        }
            /*
                Difficulty level 3:
                    This should act the same as difficulty level 2 with the following changes:
                    The user will receive a series of colors as words, as text color, and as background color (ex. "Red", "Blue", "Green", etc.)
                    The computer will randomly choose either to check the word as text, as a color, or as background color
                    The user must type in the colors in the correct order
                    All of the text words, the text colors and the background colors should be stored to be checked later
            */
        

        }
        else {
            System.out.println("Wrong number, try again.");
        }
    }

    // This method should take in a String array as a parameter and print out each element in the array.
    public static void printArray(String[] arr){
        for(int i = 0; i < arr.length; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
	}


    // This method can be called to return a random color. This syntax is the correct syntax for the Colors class. 
    public static String getColorWord(){
        int rand = (int)(Math.random()*5);
        switch (rand){
            case 0: return "Purple";
            case 1: return "Red";
            case 2: return "Green";
            case 3: return "Yellow";
            case 4: return "Blue";
            default: return "White";
        }
    }

    // This method can be called to delay for a certain number of seconds.
    // The parameter count represents the number of seconds to delay.
    public static void delay(int count){
        for (int i = 0; i < count; i++) {
			System.out.print(count-i);
			try{
				Thread.sleep(1000);
			}
			catch(InterruptedException e){
				e.printStackTrace();
			}
        }
    }
}
