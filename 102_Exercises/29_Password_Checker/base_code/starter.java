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
		int i = 0;
        while(sc.hasNextLine()){		//Checks if there's a nextLine, breaks if none found.
            String line = sc.nextLine();
            passwords[i] = line;
			i++;
        }  

		/* ----------------------------------------------------------------------------------------- */
		// Start here, use the array passwords
        int numberofstrength = 0;
        int strength0 = 0;
        int strength1 = 0;
        int strength2 = 0;
        int strength3 = 0;
        for(int i1 = 0; i1 < passwords.length; i1++){
            String word = passwords[i1]+" ";
            if((((word.indexOf(" "))>=8))&&((word.contains("!")||word.contains("@")||word.contains("#")||word.contains("$")||word.contains("%")||word.contains("^")||word.contains("&")||word.contains("*")))){
                strength3++;
            }
            else if((word.indexOf(" "))>=8){
                strength1++;
            }
            else if((word.contains("!")||word.contains("@")||word.contains("#")||word.contains("$")||word.contains("%")||word.contains("^")||word.contains("&")||word.contains("*"))){
                strength2++;
            }
            else{
                strength0++;
            }

        }
        System.out.println("Number of Strength Level 0 passwords: "+strength0);
        System.out.println("Number of Strength Level 1 passwords: "+strength1);
        System.out.println("Number of Strenght Level 2 passwords: "+strength2);
        System.out.println("Number of Strength Level 3 passwords: "+strength3);
        

		
	}
}
