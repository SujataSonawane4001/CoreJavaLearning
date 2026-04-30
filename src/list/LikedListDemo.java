package list;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

public class LikedListDemo {

	public static void main(String[] args) 
	{
		// LinkedList<String> name=new LinkedList<String>();
		List<String> name=new LinkedList<String>();    
		name.add("Java");
		name.add("Python");
		name.add("Ruby");
		name.add("Small Talk");    
		name.add("Java Script");
		name.add(null);
		name.add(null);
		
		// Size of LinkedList
		System.out.println("Size :"+name.size());
		
		// To print the LinkedList
		System.out.println("LinkedList :"+name);
		
		// To remove duplicate null value
		System.out.println("LinkedList before removing duplicate object :"+name);
		System.out.println("Removed Object Is :"+name.remove(6));
		System.out.println("LinkedList after removing duplicate object :"+name);
		
		// To add the value in the middle of the LinkedList
		System.out.println("LinkedList before adding the object :"+name);
		name.add(2,"HTML");
		System.out.println("LinkedList before adding the object :"+name);
		
		
		// To modify any value from LinkedList
		System.out.println("LinkedList before modifying the object :"+name);
		name.set(3,"c++");
		System.out.println("LinkedList after modifying the object :"+name);
		
		
		// To read the LinkedList by Iterator 
		Iterator<String> itr=name.iterator();
		while(itr.hasNext())    // This method will verify the data is present in the LinkedList or not
		{
			System.out.println("Language's Name :"+itr.next());
		}
	}
}


      // ArrayList VS LinkedList :- 
      /* i) ArrayList uses dynamic array to store the elements internally. while the LinkedList uses doubly
       *    LinkedList to store the elements
       * ii)When searching operations are more in that case use ArrayList while insertion and deletion 
       *    operations are more the use LinkedList.
       */
