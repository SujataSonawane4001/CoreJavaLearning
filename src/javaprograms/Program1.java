package javaprograms;

import java.util.Scanner;

public class Program1 {

	   // Program 1 :- Swapping of two numbers 
	
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter first number :");
		int n1=sc.nextInt();
		System.out.println("Enter second number :");
		int n2=sc.nextInt();
		
		System.out.println("Numbers before swapping n1="+n1+" and "+"n2="+n2);
		int n3=n1;
		n1=n2;
		n2=n3;
		System.out.println("Numbers after swapping n1="+n1+" and "+"n2="+n2);

	}

}
