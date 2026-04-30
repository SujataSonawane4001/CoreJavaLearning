package string;

public class StringObjects {

	public static void main(String[] args) 
	{
		// There are two ways to create the String objects 
		// 1) By new Keyword :- 
		      String s1=new String("Java");
		      System.out.println(s1);
		      
		 // String object creation by new keyword is not recommended because two objects gets created here
		 /* i) With new keyword one object is created and that object is created in heap area. and s1 will
		  *    point to this object
		  * ii)another object is created by literals i,e " " and this object gets stored in String Constant 
		  *    pool (SCP) and JVM will internally point toward this object.
		  */
		      
		 
		// 2) By String literals :- 
		      String s2="Selenium";
		      System.out.println(s2);
		  
	   // String object creation by this way is more recommended because single object gets created here
	   /* i) Here only object is created and gets stored in SCP
	    * ii)More recommended as only single object is created here
	    */
	    
		      
	     // String Constant Pool (SCP):- 
		 /* i) String constant pool is a special memory section in heap memory specially used to store the
		  *    string objects created using string literals
		  * ii)In string constant pool no two string will have same content
		  * iii)Whenever we create the String object using literals, JVM first check the content of the object
		  *     to be created. 
		  * iv) If object with same content occurs then JVM will return different reference for that same
		  *     object but it will not create the two different objects
		  * v) If different content occurs then and only then JVM will allow to create the two different
		  *    objects
		  */
		      

	}

}
