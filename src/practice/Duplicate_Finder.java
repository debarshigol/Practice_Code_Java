package practice;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class Duplicate_Finder {

	public static void main(String[] args) {
		int[] inputArray = {4, 3, 2, 7, 8, 2, 3, 1, 3};
        
        List<Integer> duplicateElements = findDuplicates(inputArray);
        
        System.out.println("Duplicate elements: " + duplicateElements);
	}
		    
		  	public static List<Integer> findDuplicates(int[] nums) {
		        // HashSet to keep track of elements we have already seen
		        HashSet<Integer> seen = new HashSet<>();
		        // HashSet to store the duplicates (prevents adding the same duplicate multiple times)
		        HashSet<Integer> duplicates = new HashSet<>();
		        
		        for (int num : nums) {
		            // If the element is already in the 'seen' set, it's a duplicate
		            if (!seen.add(num)) {
		                duplicates.add(num);
		            }
		        }
		        
		        // Convert the duplicates set to a list to return
		        return new ArrayList<>(duplicates);
		    }

}
