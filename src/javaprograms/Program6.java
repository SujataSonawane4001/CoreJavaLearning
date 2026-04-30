package javaprograms;

import java.util.Scanner;
      // Program 6 :- Count the digits in a number
public class Program6 {

	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Number :");
		int num=sc.nextInt(),count=0,rev=0;
		
		while(num!=0)
		{
			rev=rev*10+num%10;
			num=num/10;
			
			if(num>=0)
			{
				count++;
			}
		}
		System.out.println("Total digits in a number :"+count);
	}


}
