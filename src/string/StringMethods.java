package string;

public class StringMethods {

	public static void main(String[] args) 
	{
		// 1) Starts with Ends with method
		String s1="This is Java Programming";
		System.out.println(s1.startsWith("This"));
		System.out.println(s1.endsWith("programming"));
		
		
		// 2) Equals and equals ignore case
		String s2="Eclipse IDE";
		String s3="eclipse IDE";
		System.out.println(s2.equals(s3));
		System.out.println(s2.equalsIgnoreCase(s3));
		
		
		// 3) Concatenation of two Strings 
		String s4="abc",s5="xyz";
		System.out.println(s4.concat(s5));
		
		
		
		
		// 4) ToString -----> Used to represent the String object
		String s6=new String("Java Class");
		System.out.println(s6.toString());
		
		
		// 5) Compare To ------> Compares two Strings lexicographically
		String s7="Hiiii",s8="Hii";
		System.out.println(s7.compareTo(s8));
		
		// 6) To Upper Case
		String s9="real madrid football club";
		System.out.println(s9.toUpperCase());
		
		// 7) To lower Case
		String s10="CHROME BROWSER";
		System.out.println(s10.toLowerCase());
		
		// 8) Split Method
		String s11="Java,Python,Ruby,Pearl,C#";
		String[] lang=s11.split(",");
		System.out.println(lang[0]);
		System.out.println(lang[1]);
		System.out.println(lang[2]);
		System.out.println(lang[3]);
		System.out.println(lang[4]);
		
		
		String s12="Dell Lenovo Asus Samsung HP";
		String[] laptop=s12.split(" ");
		System.out.println(laptop[0]);
		System.out.println(laptop[1]);
		System.out.println(laptop[2]);
		System.out.println(laptop[3]);
		System.out.println(laptop[4]);
		
		// 9) Length of String ----> This method counts everything including " "(space) and Special characters
		String s13="Java Application@123";
		System.out.println(s13.length());
		
		// 10) CharAt method ----> Indexing starts from Zero
		String s14="JRE System Library";
		System.out.println(s14.charAt(5));
		
		// 11) IndexOf method ----> Indexing starts from Zero
		String s15="Selenium WebDriver";
		System.out.println(s15.indexOf('e'));
		
		// 12) Trim method 
		String s16="     Hello Java      ";
		System.out.println(s16.trim());
		
		// 13) IsEmpty method
		String s17=" ";
		System.out.println(s17.isEmpty());
		
		
		// 14) SubString method
		String s18="Java Project";
		System.out.println(s18.substring(3));
		
		
		String s19="Project Explorer";
		System.out.println(s19.substring(0, 3));
		
	}

	
	// Why StringBuffer and StringBuilder ? 
	/* i) Once we create an String object later on we can not modify it. by using assignment operator we can 
	 *    create but that acquires extra memory. hence to avoid this problem we use StringBuffer and
	 *    StringBuilder. 
	 */
	
	
	// String VS StringBuffer VS StringBuilder 
	/* i)  The object created by String is immutable while the object created by StringBuffer and 
	 *     StringBuilder is mutable String object
	 * ii) String and StringBuffer objects are thread safe while StringBuilder objects are not thread safe
	 * iii)In terms of performance StringBuilder is faster as compare to String and StringBuffer
	 */
	 
}
