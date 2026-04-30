package typecasting;

public class Typecasting {

	public static void main(String[] args) 
	{
		// Type Casting :- Conversion of one data type into another data type
		// It is of two types i) Down Casting   ii) Up Casting
		
		/* i) Down Casting :- Conversion of lower data type to higher data type
		 *                  ex :- Conversion of int to double    int----> double
		 * ii) Up Casting :- Conversion of higher data type into lower 
		 *                   ex :- Conversion of double or float to int 
		 *                   double ---> int and float ----> int
		 */
		
		 // ex 1) :- Example of Down-casting (i,e Conversion of lower data type into higher)
		 int x=25;
		 float y=x;
		 System.out.println("Value of y :"+y);
		 // Down casting is automatically done by the system
		 
		 
		 
		 // ex 2) :- Example of Up-casting (i,e Conversion of higher data type into lower)
		 double d=25.25;
		 int e=(int) d;
		 System.out.println("Value of e :"+e);
		 // Up-casting is done by the programmer

	}

}
