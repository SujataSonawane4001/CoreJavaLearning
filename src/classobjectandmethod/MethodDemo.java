package classobjectandmethod;

public class MethodDemo {
	
	
	public void multiply()                                           // Non static method
	{
		int a=25,b=4,c;
		c=a*b;
		System.out.println("Multiplication="+c);
	}
	
	
	public void divide()                                             // Non static method
	{
		int a=55,b=11,c;
		c=a/b;
		System.out.println("Division="+c);
	}
	
	
	public static void print()                                       // Static method
	{
		System.out.println("Java Programming");
	}

}
