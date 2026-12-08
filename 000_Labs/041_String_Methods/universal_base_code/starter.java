/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a first name and last name with a space in the middle.");
		String name = new String(sc.nextLine());
		String lastname = name.substring((name.indexOf(" ")),name.length());
		System.out.println("The last name is:"+lastname);


		
	}
}
