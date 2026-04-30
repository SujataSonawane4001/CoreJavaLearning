package javaprograms;

import java.util.Scanner;

public class Program2 {
	
	  // Program 2 :- Reverse the number

	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Number :");
		int num=sc.nextInt();
		System.out.println("Number before Reversing :"+num);
		
		int rev=0;
		
		while(num!=0)
		{
			rev=rev*10+num%10;
			num=num/10;
		}
		System.out.println("Number after reversing :"+rev);

	}

}
