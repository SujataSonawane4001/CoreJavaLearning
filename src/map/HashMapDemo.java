package map;

import java.util.HashMap;


public class HashMapDemo {

	public static void main(String[] args) 
	{
		// To store key of any data type and value of any data type
		// HashMap hm=new HashMap();
	
		
		HashMap<Integer,String> hm=new HashMap<Integer,String>();   // For generic purpose
		hm.put(101,"Nagesh");
		hm.put(102,"Vinay");
		hm.put(103,"Sujata");
		hm.put(104,"Sanket");
		hm.put(105,"Sahiti");
		hm.put(106,"Sanket");
		
		
		
		// To print the values from HashMap
		System.out.println(hm);
		
		// To print size of an HashMap
		System.out.println("Size of HashMap :"+hm.size());
		
		// To remove the pair
		System.out.println("HashMap before removing Pair :"+hm);
		hm.remove(106);
		System.out.println("HashMap after removing Pair :"+hm);
		
		// To retrieve the value of the key
		System.out.println("Value of key 101 :"+hm.get(101));
		
		// To get all the keys from HashMap (Only Keys)
		System.out.println("Keys from HashMap are :"+hm.keySet());
		
		// To get all the values from HashMap (Only Values)
		System.out.println("Values from HashMap are :"+hm.values());
		
		// To retrieve key and value 
		System.out.println("Keys and values from HashMap :"+hm.entrySet());
	}

}

   // HashMap :- 
   /* i)  HashMap is a class which implements Map interface.
    * ii) Data can be stored in the form of key, value pairs.
    * iii) Key is unique. but we can have duplicate values.
    * iv) Insertion order not preserved (Indexing is not allowed)
    */
