package exceptionhandling;

public class TryCatchBlock {

	public static void main(String[] args) 
	{
		
		int a=50,b=0,c;
		try                                                 // Try block contains faulty/risky code
		{
			c = a / b;
			System.out.println("Division=" + c);
		}
		catch(Exception e)                                  // Catch block contains handling code        
		{
			e.printStackTrace();
		}
		finally                                             // Finally block contains cleanup code
		{
			System.out.println("Finally block executes always");
		}
		System.out.println("Hello");
	
	}

}
