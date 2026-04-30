package loop;

public class ContinueStatements {

	public static void main(String[] args) 
	{
		// Continue Statements :- It is used to break the current iteration
		// Case 1 :- 
		for(int i=6;i<=10;i++)   // 6
		{
			if(i==4)              
			{
				continue;   
			}
			System.out.println(i);    // 1  2  3  5  6   7  8  9 10 
		}
		
		
		// Case 2 :- 
		for(int i=1;i<=10;i++)
		{
			System.out.println(i);     
			if(i==4)
			{
				continue;
			}
		}

	}

}
