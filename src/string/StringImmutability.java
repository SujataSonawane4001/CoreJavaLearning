package string;

public class StringImmutability {

	public static void main(String[] args) 
	{
		// 1) By using new keyword
		String s1=new String("Hello");
		s1.concat("World");                            // String Immutability
		System.out.println(s1);
		s1=s1.concat(" World");             // Here s1 will be no longer s1="Hello"
		System.out.println(s1);             // Here s1 has become s1="Hello World" 
		
		// String Immutability :- Once we create the string object later on we can not modify that
		
		
		// 2) By using literals
		String s2="Welcome";
		s2.concat(" All");                              // String Immutability                          
		System.out.println(s2);
		s2=s2.concat(" All");              // Here also s2 will be no longer s2="Welcome"
		System.out.println(s2);            // Here s2 has become s2="Welcome All"
		
	}

}
