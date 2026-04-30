package conditionalStatements;

public class ConditionalStatements {

	public static void main(String[] args) 
	{
		// 1) If Statements 
		int a=100,b=20;
		if(a>b)
		{
			System.out.println("a is greater");
		}
		
		int value=51;
		if(value%2==0)
		{
			System.out.println("Value 50 is even");
		}
		
		
		// 2) If else statements 
		int c=51;
		if(c%2==0)
		{
			System.out.println("C is even number");
		}
		else
		{
			System.out.println("C is odd number");
		}
		
		
		char ch='D';
		if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'||
		   ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U')
		{
			System.out.println("ch is vowel");
		}
		else
		{
			System.out.println("ch is consonent");
		}
		
		
		// 3) If else if or Else if ladder
		int month=13;
		if(month==1)
		{
			System.out.println("January");
		}
		else if(month==2)                               
		{
			System.out.println("February");
		}
		else if(month==3)
		{
			System.out.println("March");
		}
		else if(month==4)
		{
			System.out.println("April");
		}
		else if(month==5)
		{
			System.out.println("May");
		}
		else if(month==6)
		{
			System.out.println("June");
		}
		else if(month==7)
		{
			System.out.println("July");
		}
		else if(month==8)
		{
			System.out.println("August");
		}
		else if(month==9)
		{
			System.out.println("September");
		}
		else if(month==10)
		{
			System.out.println("October");
		}
		else if(month==11)
		{
			System.out.println("November");
		}
		else if(month==12)
		{
			System.out.println("December");
		}
		else
		{
			System.out.println("Invalid Month");
		}
		
		
		// 4) Nested if else
		int n1=10,n2=20,n3=30;
		if(n1>n2 && n1>n3)
		{
			System.out.println("n1 is greater");
		}
		else
		{
			if(n2>n1 && n2>n3)
			{
				System.out.println("n2 is greater");
			}
			else
			{
				System.out.println("n3 is greater");
			}
		}
		
		
		// 5) Switch statements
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
		
		
		
		char chr='D';
		switch(chr)
		{
		case 'A':System.out.println("A");break;
		case 'B':System.out.println("B");break;
		case 'C':System.out.println("C");break;
		case 'D':System.out.println("D");break;
		case 'E':System.out.println("E");break;
		case 'F':System.out.println("F");break;
		default:System.out.println("Invalid Character");
	    }

		
		String str="Java";
		switch(str)
		{
		case "Python":System.out.println("Python Programming Language");break;
		case "C#":System.out.println("C# Programming Language");break;
		case "Java":System.out.println("Java Programming Language");break;
		case "Ruby":System.out.println("Ruby Programming Language");break;
		case "Pearl":System.out.println("Pearl Programming Language");break;
		}
	}

}
