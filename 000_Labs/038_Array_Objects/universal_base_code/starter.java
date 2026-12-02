/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.*;

class starter {
	public static void main(String args[]) {
		Wizard[] wizards = new Wizard[100];
		Warrior[] warriors = new Warrior[100];
		for(int i = 0; i < wizards.length; i++){
			wizards[i] = new Wizard();
			warriors[i] = new Warrior();
		}
		int startWizard = 0;
		int startWarrior = 0;
		while(wizards[wizards.length-1].isDead() == false && warriors[warriors.length-1].isDead() == false){
			wizards[startWizard].attack(warriors[startWarrior]);
			if(warriors[startWarrior].isDead() == true){
				System.out.println("Warrior number " + startWarrior + " falls");
				startWarrior ++;
			}
			if(startWizard == 100 || startWarrior == 100){

			}
			else
			warriors[startWarrior].attack(wizards[startWizard]);
			if(wizards[startWizard].isDead() == true){
				System.out.println("Wizard number " + startWizard + " falls");
				startWizard ++;
			}
		}
		if(wizards[wizards.length-1].isDead() == false){
			System.out.println("WIZARDS WIN!");
			System.out.println(100-startWizard + " survive");
		}
		if(warriors[warriors.length-1].isDead() == false){
			System.out.println("WARRIORS WIN!");
			System.out.println(100-startWarrior + " survive");
		}
	}
}
