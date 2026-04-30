package list;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class GenericDemo {

	public static void main(String[] args) 
	{
		List<String> laptop=new ArrayList<String>();
		laptop.add("Dell");
		laptop.add("HP");
		laptop.add("Lenovo");
		laptop.add("Asus");
		laptop.add("Samsung");
		laptop.add("Samsung");
		
		
		// To find size of an arrayList
		System.out.println("Size of an arraylist is :"+laptop.size());
		
		// To print the arrayList
		System.out.println("Laptops :"+laptop);
		
		// To remove any object
		System.out.println("ArrayList before removing the object :"+laptop);
		System.out.println("Removed object is :"+laptop.remove(1));
		System.out.println("ArrayList after removing the object :"+laptop);
		
		// To insert the value in the middle of the arrayList
		System.out.println("ArrayList before adding the object :"+laptop);
		laptop.add(0,"Apple");
		System.out.println("ArrayList after adding the object :"+laptop);
		
		// To modify any element from ArrayList
		laptop.set(5,"Sony");
		System.out.println("ArrayList after modifying the object :"+laptop);
		
		// To capture the element present on fourth index
		System.out.println("Element present at fourth index is :"+laptop.get(4));
		
		// Reading all elements from ArrayList by Iterator
		Iterator<String> itr=laptop.iterator();
		
		while(itr.hasNext())
		{
			System.out.println("Laptop :"+itr.next());
		}
	}
	
	   // Generic :- Java generic means it is a set of similar method or set of similar type

}
