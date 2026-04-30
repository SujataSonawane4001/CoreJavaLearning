package loop;

public class WhileLoop {

	public static void main(String[] args) 
	{
		// 1) Print first ten digits but in serial order                // For Loop ---> Exact no of iterations
		int a=3;             // Initialization
		while(a<=10)         // Condition                              
		{
			System.out.println(a);               // 1 2 3 4 6 7 8 9 10
			a++; // 2  3                            
		}
		
		
		// 2) Print even numbers between 1 to 50
		int b=2;
		while(b<=50)
		{
			System.out.println(b);
			b=b+2;
		}
		
		
		// 3) Print odd numbers between 1 to 50
		int c=1;
		while(c<=50)
		{
			System.out.println(c);
			c=c+2;
		}
		
		
		// 4) Addition of first ten digits 
		int d=1,sum=0;
		while(d<=10)
		{
			sum=sum+d;
			d++;
		}
		System.out.println("Addition="+sum);
		
		
		// 5) Factorial of a number
		int fact=1,e=1;
		while(e<=5)
		{
			fact=fact*e;
			e++;
		}
		System.out.println("Factorial="+fact);
		
		
		// 6) Square of a number
		int sq=1,pow=2,num=7,f=1;
		while(f<=pow)
		{
			sq=num*sq;
			f++;
		}
		System.out.println("Square of 7="+sq);
		
		
		// 7) Cube of a number
		int cube=1,p=3,num1=8,g=1;
		while(g<=p)
		{
			cube=num1*cube;
			g++;
		}
		System.out.println("Cube of 8="+cube);
	}

}


    // While Loop :- When you don't know exact number of iterations