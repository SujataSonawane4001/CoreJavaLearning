package string;

public class Difference {
	
	   // Difference between == operator and equals method 

	public static void main(String[] args) 
	{
		// Case 1 :- 1) New Keyword
		String s1=new String("Java");
		String s2=new String("Java");
		System.out.println(s1==s2);  
		
		/* i) In this case two objects will be created by new keyword and another two objects will be created
		 *    by literals thats why the objects created by new keyword will gets stored in heap memory with
		 *    different addresses. and one common object i,e "Java" which is created by literals i,e " " will get
		 *    stored into SCP with s1,s2 reference
		 * ii) but here objects are created by new keywords thats why s1 and s2 will gets stored on different
		 *     locations in heap memory. and == operator compares the location(address). here s1 and s2 have
		 *     different addresses in heap memory thats why result will be false in this case.
		 *    
		 */
		
		// Case 2 :- 2) Literals
		String s3="Postman",s4="Postman";
		System.out.println(s3==s4);
		
		/* i) But in the case-2 only one common object will get create by literals with different references
		 *    s3 and s4. object is common and it's location will be same in this case hence result will be true
		 */
		
		
		
		// Difference between == (Comparison Operator) and equals method :- 
		/* i) comparison operator i,e (==) compares the location (addresses) of string object while equals
		 *    method compares the content of String
		 */
		
		

	}

}
