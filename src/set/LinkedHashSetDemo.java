package set;

import java.util.Iterator;
import java.util.LinkedHashSet;

public class LinkedHashSetDemo {

	public static void main(String[] args) 
	{
		LinkedHashSet<String> myset=new LinkedHashSet<String>();
		myset.add("India");
		myset.add("Australia");
		myset.add("Spain");
		myset.add("England");
		myset.add("England");
		myset.add("France");
		
		// To print all the values from LinkedHashSet
		System.out.println(myset);
		
		// Size of myset
		System.out.println("Size :"+myset.size());
		
		// To remove the value "England" 
		System.out.println("myset before removing value :"+myset);
		myset.remove("England");   // Here england is an object
		System.out.println("myset after removing value :"+myset);
		
		
		// To retrieve all the values from LinkedHashSet one by one
		Iterator<String> itr=myset.iterator();
		while(itr.hasNext())
		{
			System.out.println("Value from LinkedHashSet is :"+itr.next());
		}
		
	}

}

         // LinkedHashSet :- 
         /* i) LinkedHashSet uses LinkedHashMap to store the objects internally
          * ii)LinkedHashSet maintains the insertion order of objects
          * iii)To maintain the insertion order of objects/elements use LinkedHashSet
          * iv) LinkedHashSet allows only one null value
          * v) Does not allow duplicate value
          */
          

