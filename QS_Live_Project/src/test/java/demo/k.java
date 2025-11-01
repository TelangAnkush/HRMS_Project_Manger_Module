package demo;

import java.util.ArrayList;

public class k 
{
	
	    public static void main(String[] args) 
	    {
	        
	        ArrayList<String> students = new ArrayList<>();

	        students.add("Ankush");
	        students.add("Yogesh");
	        students.add("Pranita");

	        System.out.println("Students: " + students);

	        // Search in ArrayList
	        if (students.contains("Pranita")) 

	        {
	            System.out.println("Pranita is in the list");
	        }

	        // Remove by index
	        students.remove(1); 
	        System.out.println("After removing Yogesh: " + students);
	    }
	


}
