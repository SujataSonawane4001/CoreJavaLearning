package javaprograms;

public class Program5 {

	  // Check whether the String is palindrome or not 
	
	public static void main(String[] args) 
	{
		String str="ABCD";
		String rev="";
		
		for(int i=str.length()-1;i>=0;i--)
		{
			rev=rev+str.charAt(i);
		}
		System.out.println("Reverse String :"+rev);
		
		if(str.equalsIgnoreCase(rev))
		{
			System.out.println("String is palindrome");
		}
		else
		{
			System.out.println("String is not palindrome String");
		}

	}

}
