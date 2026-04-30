package string;

public class StringBufferDemo {

	public static void main(String[] args) 
	{
		// 1) Append Method :- 
		      StringBuffer sb1=new StringBuffer("Selenium");
		      sb1.append(" WebDriver");
		      System.out.println(sb1);
		      
	    // 2) Length of String ----> Counts everything including " " and special characters
		      StringBuffer sb2=new StringBuffer("Java Application");
		      System.out.println(sb2.length());
		      
		// 3) Capacity Method ----> By default for empty StringBuffer object the capacity is 16
		      StringBuffer sb3=new StringBuffer("Hello");
		      System.out.println(sb3.capacity());
		     
		// 4) Reverse String 
		      StringBuffer sb4=new StringBuffer("Workspace");
		      System.out.println(sb4.reverse());
		      
		// 5) CharAt method
		      StringBuffer sb5=new StringBuffer("Palak Paneer");
		      System.out.println(sb5.charAt(3));
		    
	}

}
