package set;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class HashSetDemo {

	public static void main(String[] args) 
	{
	    HashSet myset=new HashSet();
	    myset.add(100);
	    myset.add("Java");
	    myset.add(50.50);
	    myset.add('A');
	    myset.add('A');
	    myset.add(null);
	    myset.add(null);
	    
	    
	    // To print the values from Set
	    System.out.println(myset);
	    
	    // To remove any specific value from Set
	    System.out.println("Before removing the value myset :"+myset);
	    myset.remove('A');
	    System.out.println("After removing the value myset is :"+myset);
	    
	    // To retrieve any value from Set 
	    ArrayList mylist=new ArrayList(myset);     // To convert set into list 
	    System.out.println("To print mylist :"+mylist);
	    System.out.println("Value from 3rd index :"+mylist.get(3));
	    
	    
	    // To add the value in the middle of the list
	    System.out.println("Mylist before adding the value :"+mylist);
	    mylist.add(1,true);
	    System.out.println("Mylist after adding the value :"+mylist);
	    
	    // To modify any value from Set 
	    System.out.println("Mylist before modification :"+mylist);
	    mylist.set(0,"India");
	    System.out.println("MyList after modification :"+mylist);
	    
	    // To retrieve all the data from Set one by one
	    Iterator itr=mylist.iterator();
	    while(itr.hasNext())   // has next method will verify the data is avaialble in the set or not
	    {
	    	 System.out.println("MySet values are :"+itr.next()); 
	    }
	    
	}

}


     //1) HashSet -> It is a class which implements the Set interface
     /* i)  HashSet allows the heterogeneous data 
      * ii) Insertion order not preserved (Index not supported. it works on Hashing Technique)
      * iii)Hashing Technique :- It is one of the technique in which our added data gets converted into 
      *      one unique hash value and that data gets stored into buckets so that searching and insertion
      *      operations gets performed with faster speed
      * iv)HashSet does not allow duplicate elements 
      * v) Multiple nulls are not allowed, only single null value is allowed  
      */
 