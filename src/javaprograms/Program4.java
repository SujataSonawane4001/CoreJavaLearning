package javaprograms;



public class Program4 {
	
	   // Program 4 :- Reverse the String
	
	public static void main(String[] args) 
	{
		String str="ABCD";
		System.out.println("Original String :"+str);
		String rev="";
		
		for(int i=str.length()-1;i>=0;i--)
		{
			rev=rev+str.charAt(i);
		}
		System.out.println("Reverse String :"+rev);
	}

}
