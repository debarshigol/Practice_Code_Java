package practice;

import java.util.ArrayList;
import java.util.Scanner;

public class ArraySearch {

	public static void main(String[] args) {
		// initiating an array
		int[] arr = {1,3,3,4,5,6,6,7,8,9,9};
		// creating object of Scanner class
		Scanner input = new Scanner(System.in);
		// taking input from user and storing it
		System.out.println("Enter Your number: ");
		int numSearch = input.nextInt();
		// calling the methods for doing the operation
		printList(searchArray(arr, numSearch));
		
	}
	
	// this method will take an array, and a number as input
	// will check whether it is present or not
	// if yes, then store the index number/s
	public static ArrayList<Integer> searchArray(int arr[], int num) {
		ArrayList<Integer> list = new ArrayList<Integer>();
		for(int i=0;i<arr.length;i++) {
			if(num==arr[i]) {
				list.add(i);
			}
		}
		return list;
	}
	
	// this is for printing a list
	// if it is empty, print 'Element not found'
	public static void printList(ArrayList<Integer> list) {
		
		if(list.size()==0) {
			System.out.println("Element not found");
		}
		else {
			System.out.println("Entered number is/are present at index: ");
		for(int i=0;i<list.size();i++) {
			System.out.print(list.get(i)+" ");
		}
		}
	}
	

}
