package practice;

import java.util.HashMap;

public class CharCount {

	public static void main(String[] args) {
//		count all the char occurrence of a given string
//		and print all the respective count
		String str = "Programmers are Lazy";
		char[] arr = str.toCharArray();
		
		HashMap<Object,Object> map = new HashMap<>();
		
		for(int i=0;i<arr.length;i++) {
			char charStr = arr[i];
			int count = 0;
			for(int j=0;j<arr.length;j++) {
				if(charStr == arr[j]) {
					count ++;
				}
			map.put(charStr, count);	
			}
		}
		System.out.println("Count of Char will be: ");
		
		map.forEach((key, value) -> System.out.println("'"+key+"'" + " -> " + value));
	}

}
