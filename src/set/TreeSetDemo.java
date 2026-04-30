package set;

import java.util.Iterator;
import java.util.TreeSet;

public class TreeSetDemo {

	public static void main(String[] args) 
	{
		TreeSet<Character> myset=new TreeSet<Character>();
		myset.add('Z');
		myset.add('F');
		myset.add('V');
		myset.add('C');
		myset.add('S');
		myset.add('A');
		myset.add('B');
		
		// To print all the values from tree set 
		System.out.println(myset);
		
		// To retrieve all the values from tree set one by one
		Iterator<Character> itr=myset.iterator();
		while(itr.hasNext())
		{
			System.out.println("Value from Tree Set :"+itr.next());
		}
	}

}


     // TreeSet :- 
     /* i)  TreeSet uses TreeMap to store the values internally
      * ii) By default TreeSet maintains the ascending order
      * iii)TresSet also does not allow any duplicate value 
      * in) TreeSet does not allow even single null value, if you insert the null value in TreeSet then it 
      *     will throw "NullPointerException"
      */     
