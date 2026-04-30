package exceptionhandling;

public class RunTimeExceptionExample {

	public static void main(String[] args) 
	{
		
		int a=50,b=0,c;
		try
		{
		c=a/b;
		System.out.println(c);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
		
		System.out.println("Hello");
		
		
		
		
    }
	
	
	
	// CompileTimeException VS RuntimeException :- 
	/* i) Such exceptions which are compiler able to checked at compile time only we can call them as 
	 *    compile time exception while some exceptions are there which compiler can not check them at compile
	 *    time we can call them as runtime exception.
	 * ii)When checked exception occurs program will not get compile successfully while in case of Unchecked
	 *    exception program compiles fine.
	 * iii) FileNotFoundxception, ClassNotFoundException, IOException, SQLException etc these are the examples
	 *      of compile time exception while ArithmeticException, NullPointerException, ArrayIndexOutOfBoundException,
	 *      StringIndexOutOfException etc are the examples of RunTimeException.
	 *    
	 */
	

}
