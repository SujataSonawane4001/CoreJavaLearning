package datatypes;

public class Datatypes {

	String str;
	int[] arr;
	boolean bt1;
	public static void main(String[] args) 
	{
		
		// Primitive data types                                     Size                    Default Value 
		int a=10;                                                     
		System.out.println("Value of a :"+a);                   // 4 bytes                        0
		byte b=127;     
		System.out.println("Value of b :"+b);                   // 1 byte                         0
		char c=65;
		System.out.println("Value of c :"+c);                   // 2 bytes                     '\u0000'
		short s=100;
		System.out.println("Value of s :"+s);                   // 4 bytes                        0
		long l=9876543210l;
		System.out.println("Value of l :"+l);                   // 8 bytes                        0l
		float f=50.20f;
		System.out.println("Value of f :"+f);                   // 4 bytes                       0.0f
		double d=100.50d;
		System.out.println("Value of d :"+d);                   // 8 bytes                       0.0d
		boolean status=10>2;
		System.out.println("Status :"+status);                  // 1 bit                        false
		
		// Primitive Data types :- 
		/* i) These are the data types which have their own default value
		 * ii)These are the data types which have fixed size
		 */
		
		
		// Non primitive data types :- 
		String s1="Java Programming";
		System.out.println("String is :"+s1);
		
		
		int[] num= {10,20,30,40,50};
		System.out.println(num[0]);
		System.out.println(num[1]);
		System.out.println(num[2]);
		System.out.println(num[3]);
		System.out.println(num[4]);
		
		
		// Non primitive data types :- 
		/* i) Non primitive data types does not have fixed value
		 * ii)Non primitive data type have default value null 
		 */
		
		Datatypes obj=new Datatypes();
		System.out.println("Default Size of String str :"+obj.str);
		System.out.println("Default size of int[] arr :"+obj.arr);
		System.out.println("Default size of bt1 :"+obj.bt1);

	}

}
