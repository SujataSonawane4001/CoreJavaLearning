package exceptionhandling;

import java.io.FileInputStream;

public class CompileTimeExceptionExample {

	public static void main(String[] args) 
	{
		  try
		  {
	       FileInputStream fis = new FileInputStream("d://abc.txt");
		  }
		  catch(Exception e)
		  {
			  e.printStackTrace();
		  }
		
	    System.out.println("Hello");

	}
	
	
	

}
