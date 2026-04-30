package polymorphism;

public class Overloading1 {

	public static void main(String[] args) 
	{
		Overloading1 o1=new Overloading1();
		o1.add();
		o1.add(200);
		o1.add(20, 30);
		o1.add(20, 30, 40);
		o1.add(75, 20.20);
		o1.add(55.21, 30);

	}
	
	public void add()                                                // No arguments
	{
		System.out.println("Addition is 100");
	}
	
	public void add(int sum)                                         // One argument
	{
		System.out.println("Addition="+sum);
	}
	
	public void add(int a,int b)                                    // Two arguments
	{
		int c=a+b;
		System.out.println("Addition="+c);
	}
	
	public void add(int a,int b,int c)                              // Three arguments
	{
		int d=a+b+c;
		System.out.println("Addition="+d);
	}
	
	
	public void add(int a,double b)                       // Two arguments with different data types
	{
		double c=a+b;
		System.out.println("Addition="+c);
	}
	
	public void add(double a,int b)           // Two arguments with different data types but order has changed
	{
		double c=a+b;
		System.out.println("Addition="+c);
	}
	
	
	

}
