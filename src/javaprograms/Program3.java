package javaprograms;

import java.util.Scanner;

public class Program3 {
	
	   // Program 3 :- Check whether the number is palindrome number or not

	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number :");
		int num=sc.nextInt();
		System.out.println("Number before reversing :"+num);
		int originalNumber=num;
		int rev=0;
		while(num!=0)
		{
			rev=rev*10+num%10;
			num=num/10;
		}
		System.out.println("Number after reversing :"+rev);
		int revNum=+rev;
		
		if(originalNumber==revNum)
		{
			System.out.println("Number is palindrome number");
		}
		else
		{
			System.out.println("Number is not palindrome number");
		}
		
		
		
		

	}

}
