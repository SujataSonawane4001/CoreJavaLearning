package exceptionhandling;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
                                                               
class ReadandSave {
	
	void readData() throws FileNotFoundException
	{
		FileInputStream fis=new FileInputStream("d://abc.txt");
	}
	
	void saveData() throws FileNotFoundException
	{
		FileOutputStream fos=new FileOutputStream("d://xyz.txt");
	}
	
}

public class ThrowsKeyword {
	
	public static void main(String[] args) 
	{
		ReadandSave rs=new ReadandSave();
		try
		{
		    rs.readData();
		    rs.saveData();
		}
		catch (Exception e)
		{
			e.printStackTrace();
		}
		System.out.println("Hello");
	}

	
	
	// Throws Keyword :- 
	/* i) Throws keyword basically used to give an information to the caller method that if inside any method
	 *    exception occurs and caller methods wants to call such method then caller method itself will need
	 *    to provide handling code.
	 * ii)Throws keyword is used for checked exceptions only. Unchecked exceptions occurs mainly due to
	 *    programmer mistake hence programmer will handle unchecked exceptions by own
	 */
}
