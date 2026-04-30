package loop;

public class BreakStatements {

	public static void main(String[] args) 
	{
		// Break Statements :- It is used to break the flow of loop and switch case
		// Case 1:- 
		for(int i=1;i<=10;i++)
		{
			if(i==4)     // 4       
			{
				break;
			}
			System.out.println(i);   // 1 2 3
		}
		
		
		// Case 2:- 
		for(int i=4;i<=10;i++)
		{
			System.out.println(i);   // 1  2  3   4
			if(i==4)
			{
				break;
			}
		}

		
		// Switch Case :- 
	    int weekday=2;
	    switch(weekday)
	    {
	    case 1:System.out.println("Sunday");break;
	    case 2:System.out.println("Monday");break;
	    case 3:System.out.println("Tuesday");break;
	    case 4:System.out.println("Wednesday");break;
	    case 5:System.out.println("Thursday");break;
	    case 6:System.out.println("Friday");break;
	    case 7:System.out.println("Saturday");break;
	    default:System.out.println("Invalid Day");
	    }
	    
	    
	    char ch='C';
	    switch(ch)
	    {
	    case 'A':System.out.println("A");break;
	    case 'B':System.out.println("B");break;
	    case 'C':System.out.println("C");break;
	    case 'D':System.out.println("D");break;
	    case 'E':System.out.println("E");break;
	    }
	}

}
