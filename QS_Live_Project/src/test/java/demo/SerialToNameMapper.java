package demo;
import java.util.HashMap;
import java.util.Map;

	
	public class SerialToNameMapper 
	{

	    // Function to get name by serial number
	    public static String getNameBySerial(int serialNumber) 
	    {
	        // Store mapping of serial number to names
	        Map<Integer, String> nameMap = new HashMap<>();	
	        nameMap.put(1, "Ankush");
	        nameMap.put(2, "Yogesh");
	        nameMap.put(3, "Pranita");

	        // Return name if present, else default message
	        return nameMap.getOrDefault(serialNumber, "No name found for this serial number");
	    }

	    public static void main(String[] args) 
	    {
	        // Example usage
	        System.out.println(getNameBySerial(1)); // Ankush
	        System.out.println(getNameBySerial(2)); // Yogesh
	        System.out.println(getNameBySerial(3)); // Pranita
	        System.out.println(getNameBySerial(4)); // No name found for this serial number
	    }
	

}
