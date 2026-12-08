/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		String printword = "";
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a word.");
		String word = sc.nextLine();
		String word1 = new String(word);
		for(int i = 0; i < word1.length(); i++){
			printword = word1.substring(i,(i+1));
			System.out.println(printword);
		}



		
	}
}
