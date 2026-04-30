package string;

public class Program1 {
	
	// 1) To reverse a String 

	public static void main(String[] args) 
	{
		String str="ABCDE",rev="";
		for(int i=str.length()-1;i>=0;i--)
		{
			rev=rev+str.charAt(i);
		}
		System.out.println("Reverse String :"+rev);
	}
}
