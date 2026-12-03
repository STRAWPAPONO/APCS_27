/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.*;

class starter {
	public static void main(String args[]) {
		// Your code goes below here
		int numofbattles = 100;
		Wizard [] wizard = new Wizard[numofbattles];
		for(int i=0; i<wizard.length; i++){
			wizard[i] = new Wizard();
		}

		Warrior [] warrior = new Warrior[numofbattles];
		for(int i=0; i<wizard.length; i++){
			warrior[i] = new Warrior();
		}
		int warremaining = 0;
		int wizremaining = 0;  

		while ((warremaining < numofbattles) && (wizremaining < numofbattles)) {
    		wizard[warremaining].attack(warrior[wizremaining]);      

    	if (warrior[wizremaining].isDead()) {
        	wizremaining++;                         
    	} else {
        warrior[wizremaining].attack(wizard[warremaining]);   
        if (wizard[warremaining].isDead()) {
            warremaining++;                        
        }
    }
}
	if(warremaining==numofbattles){
		System.out.println("The Warriors have won!");
		System.out.println((numofbattles-wizremaining)+" warriors remain.");
	}
	if(wizremaining==numofbattles){
		System.out.println("The Wizards have won!");
		System.out.println((numofbattles-warremaining)+" wizards remain.");
	}
	}
}
