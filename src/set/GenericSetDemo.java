package set;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class GenericSetDemo {

	public static void main(String[] args) 
	{
		Set<String> myset=new HashSet<String>();
		myset.add("Java");
		myset.add("Selenium WebDriver");
		myset.add("Go");
		myset.add("HTML");
		myset.add("HTML");
		myset.add("CSS");
		myset.add("Java Script");
		
		
		
		// To print the values form HashSet
		System.out.println(myset);
		
		// To remove any specific value
		System.out.println("MySet before removing value :"+myset);
		myset.remove("HTML");
		System.out.println("MySet after removing value :"+myset);
		
		// To retrieve any specific value
		ArrayList<String> mylist=new ArrayList<String>(myset);
		System.out.println("Specific Value from list :"+mylist.get(2));
	
		// To add value in the middle of the list
		System.out.println("Mylist before adding the value :"+mylist);
		mylist.add(3,"Appium");
		System.out.println("Mylist after adding the value :"+mylist);
		
		// To modify the value
		System.out.println("Mylist before modifying the value :"+mylist);
		mylist.set(4,"Python");
		System.out.println("Mylist after modifying the value :"+mylist);
		
		
		// To retrieve all the values from Set one by one
		for(Object x:myset)
		{
			System.out.println(x);
		}
		
		

	}

}
