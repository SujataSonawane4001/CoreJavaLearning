package exceptionhandling;

class AgeInvalidException extends RuntimeException {
	
	AgeInvalidException(String msg)
	{
		super(msg);
	}
}

public class ThrowKeywords {

	public static void main(String[] args) 
	{
		int age=12;
		try
		{
			if (age < 18) 
			{
				throw new AgeInvalidException("Your age is below 18. you can not vote");
			}
			else
			{
				System.out.println("You can vote successfully");
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		System.out.println("Hello");
	}
	
}


    // throw keyword :- 
    /* i) Mostly we don't use throw keyword for pre define exceptions. It is used for custom exceptions or
     *    user defined exceptions
     * ii)by using throw keyword programmer use it to create exception object manually. but to handle the 
     *    exception we need to use try catch block
     * iii) throw keyword can be used for both checked and unchecked exceptions but mostly it is used for
     *      custom Exceptions (Most of the times we create the custom exceptions as a part of RunTimeExceptions)
     * iv) You can not write any statement after throw statement.
     */
