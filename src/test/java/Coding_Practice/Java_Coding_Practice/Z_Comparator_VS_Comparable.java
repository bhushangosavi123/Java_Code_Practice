package Coding_Practice.Java_Coding_Practice;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
public class Z_Comparator_VS_Comparable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 ArrayList<Emp> list = new ArrayList<>();
	        list.add(new Emp("Pratik", "94334575674", 256));
	        list.add(new Emp("Pradip", "94353756754", 247));
	        list.add(new Emp("Bhushan", "9437587554", 243));
	        list.add(new Emp("Suraj", "953464854", 242));
	        list.add(new Emp("Roshan", "9423654654", 249));
	        list.add(new Emp("Prakash", "945878454", 240));

	        System.out.println("Before Sorting: " + list);

	        // Sort using Comparable (natural order)
	        Collections.sort(list,new IDComparator());

	        System.out.println("After Sorting: " + list);
	    }
	}







	// Emp class must implement Comparable
	class Emp implements Comparable<Emp> {
	    String name;
	    String phone;
	    int empId;

	    
	    //Constructor
	    public Emp(String name, String phone, int empId) {
	        this.name = name;
	        this.phone = phone;
	        this.empId = empId;
	    }

	    @Override
	    public String toString() {
	    	
	    	return name + " - " + phone + " - " + empId;
	 
	    }
	    
	    // Natural ordering by empId
	    @Override
	    public int compareTo(Emp other) {
	        //return Integer.compare(this.empId, other.empId);
	    	return this.empId - other.empId;
	    }
	    
	     
	    
	}
	
	
	
	// IDComparator class must implement Comparator
		class IDComparator implements Comparator<Emp> {
			String name;
		    String phone;
		    int empId;
		
			 @Override
			    public int compare(Emp o1,Emp o2) {
			        
			    	return o1.empId - o2.empId;
			    }
		
		
		
		
		
		
		}