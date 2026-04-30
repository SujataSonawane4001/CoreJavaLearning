package array;

public class SumOfElementsInArray {
	
	  //Program 1 :- Sum of elements in an array

	public static void main(String[] args) 
	{
		int [] arr= {10,20,30,40,50};
		int sum=0;
		for(int i=0;i<=arr.length-1;i++)
		{
			sum=sum+arr[i];
		}
		System.out.println("Addition="+sum);
		
		
		// Program 2 :- Find the element in array is presernt or not
		char[] ch= {'a','b','c','d','e'};
		char value='z';
		boolean status=false;
		for(int i=0;i<=ch.length-1;i++)
		{
			if(value==ch[i])
			{
				status=true;
			}
		}
		System.out.println("Status is :"+status);
		if(status==true)
		{
			System.out.println("z value is present in array");
		}
		else
		{
			System.out.println("z value is not present in array");
		}
		
	}
	
	
	

}
