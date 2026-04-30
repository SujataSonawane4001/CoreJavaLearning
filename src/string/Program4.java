package string;

    // Program 4 : How to remove junk and special characters from String

public class Program4 {

	public static void main(String[] args) 
	{
		String str="Java@123";
		str=str.replaceAll("[^a-zA-Z0-9]","");
		System.out.println(str);
		
		String str1="Selenium@456";
		str1=str1.replaceAll("[^a-zA-Z@]","");
		System.out.println(str1);
	}

}
