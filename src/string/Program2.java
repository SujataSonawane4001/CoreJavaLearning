package string;

public class Program2 {
	
	  // Program 2: Check whether the String is palindrome or not

	public static void main(String[] args) 
	{
		String str="ICICI",rev="";
		for(int i=str.length()-1;i>=0;i--)
		{
			rev=rev+str.charAt(i);
		}
		System.out.println("Rverse String :"+rev);
		
		if(rev.equals(str))
		{
			System.out.println("String is palindrome string");
		}
		else
		{
			System.out.println("String is not palindrome String");
		}
	}

}
