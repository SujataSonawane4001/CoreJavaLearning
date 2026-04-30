package wrapperclasses;

public class WrapperDemo1 {

	public static void main(String[] args) 
	{
		int a=50;                               // a is a variable of integer type 
		System.out.println("Value of a :"+a);
		
		Integer b=50;                          // b is wrapper class object of integer type
		System.out.println("Value of b :"+b);
		
		// Wrapper Class :- 
		/* i)Wrapper class is a class which converts the primitive data types like int,char,boolean
		 *   into object
		 * ii)We can use wrapper class only for primitive data types. can not use for non primitive data types
		 * 
		 * iii)        Primitive Data type                         Wrapper Class
		 *                  int              ------------->           Integer
		 *                  short            ------------->           Short
		 *                  long             ------------->           Long
		 *                  byte             ------------->           Byte
		 *                  char             ------------->           Character
		 *                  boolean          ------------->           Boolean
		 *                  float            ------------->           Float
		 *                  double           ------------->           Double
		 *               
		 * iv) Non primitive data types like String, array etc these are already objects in java that's why
		 *     they don't need wrapping.
		 *     
		 * v) Scenario 1 :- Convert String -----> int,double,boolean,char 
		 *    To convert String into Integer 
		 *     String ----> int       Integer.parseInt(String value)
		 *     String ----> double    Double.parseDouble(String value)
		 *     String ----> boolean   Boolean.parseBoolean(String value)
		 *     String ----> char      Not possible (Can not convert multiple characters into single character)
		 *    
		 *    Scenario 2 :- int,double,boolean,char ----> String
		 */
		

	}

}
