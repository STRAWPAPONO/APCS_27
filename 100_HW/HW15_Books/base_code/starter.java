/*
 *	Author:
 *  Date:
*/

import java.util.*;
import java.io.*;

class starter {
	public static void main(String args[]) throws FileNotFoundException {
		int numofwords = 0;
		Scanner sc = new Scanner(System.in);
		System.out.println("Please enter the file name of one of the text files in the \'books\' folder: (Ex: test.txt)");
		String textFile = sc.nextLine();	// This is one of the files in the 'books' folder. It MUST exist.
		String[] arr = fillArray(textFile);		// Uses the fillArray method that has been built below. This fills the array 'arr' with each word individually in the text file.
		System.out.println();


		/*
			The only time you should use Scanner with (System.in) is within the 'main' method.
			At no point should any other method use Scanner(System.in)
		*/
		while(true){
			System.out.println("What action would you like to take?");
			System.out.println("1. Check text file (file)");
			System.out.println("2. Print the text given (print)");
			System.out.println("3. Print the text backwards (printBack)");
			System.out.println("4. Print a certain number of words (printNum)");
			System.out.println("5. Change the text file (change)");
			System.out.println("6. Check the number of words in a text (check)");
			System.out.println("7. Most common word (common)");
			String choice = sc.nextLine();
			System.out.println();
			if(choice.equalsIgnoreCase("file")){
				System.out.println(textFile);
			}
			else if(choice.equalsIgnoreCase("print")){
				printsArray(arr);
			}
			else if(choice.equalsIgnoreCase("printBack")){
				printsArrayBack(arr);
			}
			else if(choice.equalsIgnoreCase("printnum")){
				System.out.println("How many words of the text would you like to print");
				numofwords = sc.nextInt();
				printsNumber(arr,numofwords);
				
			}
			else if(choice.equalsIgnoreCase("change")){
				System.out.println("What is the file name of the text? (Ex. joe.txt)");
				textFile = sc.nextLine();
				arr = fillArray(textFile);
			}
			else if(choice.equalsIgnoreCase("check")){
				System.out.println("What word/phrase would you like to check?");
				String checkedword = sc.nextLine();
				int repeat = checksArray(arr, checkedword);
				System.out.println("There are "+repeat+" many \""+checkedword+"\" in "+textFile);
			}
			else if(choice.equalsIgnoreCase("common")){
				String commonword = mostCommon(arr);
				System.out.println("The most common word in the text is: "+commonword);
			}
			else{
				System.out.println("Invalid Input");
			}
			// Your code goes here.

			System.out.println("----------");
		}
	}


	/* ---------------------------------------------------------------------------------------
		The printsArray method prints the entire array given.
	*/
	public static void printsArray(String[] arr){
		for(int i = 0; i < arr.length; i++){
			System.out.print(arr[i]+" ");
		}
	}


	/* ---------------------------------------------------------------------------------------
		The printsArrayBack method prints the entire array given in opposite order.
	*/
	public static void printsArrayBack(String[] arr){
		int front = 0;
		int back = arr.length-1;
		while(front<back){
			String k = arr[front];
			arr[front] = arr[back];
			arr[back] = k;
			front++;
			back--;
		}
		for(int i = 0; i < arr.length; i++){
			System.out.print(arr[i]+" ");
		}
	}


	/* ---------------------------------------------------------------------------------------
		The printsNumber method prints "num" words out of the entire given array.
		If the number is larger than the number of words in the array, it tells the user too large and to try again.
			This should immediately end the method.
	*/
	public static void printsNumber(String[] arr, int num){
		if(num > arr.length || num<0){
			System.out.println("Number out of bounds. Try Again.");
			return;
		}
		for(int i = 9; i < num; i++){
			System.out.println(arr[i]+" ");
		}

	}


	/* ---------------------------------------------------------------------------------------
		The checksArray method checks the given array for a given String.
		It counts the number of occurences that the given String shows up.
		The count is returned to the call.
	*/
	public static int checksArray(String[] arr, String word){
		int repeat = 0;
		for(int i = 0; i < arr.length; i++){
			if(arr[i].equalsIgnoreCase(word)){
				repeat++;
			}
		}
		return repeat;
	// Dummy value, delete when needed.
	}


	/* ---------------------------------------------------------------------------------------
		The mostCommon method finds the most common word in the given array.
		It returns the String of the most common word.
		This is a harder method but is doable!
		Do this one last!
	*/
	public static String mostCommon(String[] arr){
		String mostcommon = arr[0];
		int numberoftimes = 0;
		for(int i = 0; i < arr.length; i++){
			int currentnumber = checksArray(arr, arr[i]);
			if(currentnumber > numberoftimes){
				numberoftimes = currentnumber;
				mostcommon = arr[i];
			}
		}
		return mostcommon;	// Dummy value, delete when needed.
	}




	// ---------------------------------------------------------------------------------------
	/*
		The fillArray method returns an array filled of all of the words in a given text file (String).
		Each word is slotted into its own index in the array.
		The array length is the number of words in the text file.
		A precondition is that "String args" must be a valid .txt file stored in the "books" folder.
	*/
	public static String[] fillArray(String arg) throws FileNotFoundException {
		File text = new File("./books/" + arg);
		Scanner sc = new Scanner(text);
		int lineNumber = 0;
		while(sc.hasNext()){
			sc.next();
			lineNumber++;
		}

		String[] arr = new String[lineNumber];
		sc = new Scanner(text);
		for(int i = 0; i < lineNumber; i++){
			arr[i] = sc.next();
        }
		return arr;
	}

}
