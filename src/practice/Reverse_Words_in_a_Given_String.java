package practice;

import java.util.ArrayList;

public class Reverse_Words_in_a_Given_String {

	public static void main(String[] args) {
//		Write a Java program to reverse the words in a given string 
//		sentence without using built-in split or reverse functions.
//		Example: Input: "Java is fun" → Output: "fun is Java"
		String str = "Java is fun";
		String[] words = str.split(" ");
		for(int i=words.length-1;i>=0;i--) {
			System.out.printf("%s",words[i]+" ");
		}
		
	}
	

}
