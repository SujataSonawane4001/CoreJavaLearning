package list;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ArrayListDemo {

	public static void main(String[] args) 
	{
		
		List li=new ArrayList();
		li.add(100);
		li.add("Java");
		li.add(false);
		li.add(50.50);
		li.add('A');
		li.add('A');
		li.add(null);
		li.add(null);
		
		
		// To calculate the length of arraylist
		System.out.println("Lenght :"+li.size());
		
		// To print the ArrayList
		System.out.println("ArrayList :"+li);
		
		// To print the specific value
		System.out.println("Value :"+li.get(4));
		
		// To remove the duplicate value
		System.out.println("ArrayList before removing the value :"+li);
		li.remove(4);
		System.out.println("ArrayList after removing the value :"+li);
		
		// To add the value in the middle of the ArrayList
		System.out.println("ArrayList before inserting the value :"+li);
		li.add(1,"Python");
		System.out.println("ArrayList after inserting the value :"+li);
		
		// To modify the value
		System.out.println("ArrayList before modifying the value :"+li);
		li.set(2,"C++");
		System.out.println("ArrayList after modifying the value :"+li);
		
		
		// To read the data from ArrayList by using Iterator
		Iterator itr=li.iterator();
		while(itr.hasNext())      // Verify data is present or not
		{
			System.out.println("Value from list :"+itr.next());        // to read next value
		}
		
		
		
		
		
		
		
		   
		
		
		
		
		
		
		
		
		
		
		
		
		

	}
	
	
	// ArrayList :- 
	/* i) ArrayList is a class which implements List interface
	 * ii)ArrayList allows heterogeneous type of Data, we can also store homogeneous type of data
	 * iii)Insertion order will be preserved (Indexing will start from Zero)
	 * iv) ArrayList allows duplicate elements
	 * v) ArrayList also allows multiple null values
	 */
	
	
	// Reading all the elements from ArrayList by Iterator
			/* Iterator :- 
			 * i) Iterator is an interface present in java.util package
			 * ii)Basically it is used to retrieve the elements one by one
			 * iii)It also a java cursor used to iterate a collection of object
			 * iv) We can use iterator for List, Set and Map interface that's we call it as an universal java cursor     
			 */

}
