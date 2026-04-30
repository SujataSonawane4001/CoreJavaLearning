package javaprograms;

import java.util.Scanner;

// Program 7 :- Count even and odd digits in a number


public class Program7 {

	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number ");
		int num=sc.nextInt();
		int even_count=0,odd_count=0,rem=0;
		while(num!=0)
		{
			rem=num%10;
			if(rem%2==0)
			{
				System.out.println(rem);
				even_count++;
			}
			else
			{
				System.out.println(rem);
				odd_count++;
			}
			num=num/10;
		}
		System.out.println("Total even Numbers :"+even_count+" "+"Total odd Numbers :"+odd_count);
    }
}
