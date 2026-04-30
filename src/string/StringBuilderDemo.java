package string;

public class StringBuilderDemo {

	public static void main(String[] args) 
	{
		// 1) Append method
		StringBuilder sb1=new StringBuilder("Eclipse");
		sb1.append(" IDE");
		System.out.println(sb1);
		
		// 2) Length of String 
		StringBuilder sb2=new StringBuilder("TestNG Annotations");
		System.out.println(sb2.length());
		
		// 3) Capacity Method 
		StringBuilder sb3=new StringBuilder("Console");
		System.out.println(sb3.capacity());
		
		// 4) Reverse String 
		StringBuilder sb4=new StringBuilder("DELL");
		System.out.println(sb4.reverse());
		
		// 5) CharAt method
		StringBuilder sb5=new StringBuilder("Debug");
		System.out.println(sb5.charAt(2));
		
		

	}

}
