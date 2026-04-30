package array;

public class ExtractEvenOddFromArray {

	 // Extract even and odd numbers form Array
	
	public static void main(String[] args) 
	{
		int[] arr= {1,2,3,4,5,6};
		
		for(int i=0;i<=arr.length-1;i++)
		{
			if(arr[i]%2==0)
			{
				System.out.println("Even no from Array :"+arr[i]);
			}
			else
			{
				System.out.println("Odd no from Array :"+arr[i]);
			}
		}

	}

}
