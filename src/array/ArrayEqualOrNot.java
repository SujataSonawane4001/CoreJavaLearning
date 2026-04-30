package array;

import java.util.Arrays;

public class ArrayEqualOrNot {
	
	  // Program 6 : Check whether two arrays are equals or not

	public static void main(String[] args) 
	{
		int a1[]= {1,2,3,4,50};
		int a2[]= {1,2,3,4,5};
		
		boolean status=Arrays.equals(a1, a2);
		
		if(status==true)
		{
			System.out.println("Two arrays are equal");
		}
		else
		{
			System.out.println("Two arrays are not equal");
		}
	}

}
