package javaprograms;

public class Program8 {
	
	// Program 8 :- Sum of digits in a number

	public static void main(String[] args) 
	{
		int num=1234;
		
		int sum=0;
		
		while(num>0)
		{
			sum=sum+num%10;
			num=num/10;
		}
		System.out.println("Sum of digits in a number :"+sum);
	}

}
