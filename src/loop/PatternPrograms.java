package loop;

public class PatternPrograms {

	public static void main(String[] args) 
	{
		// Pattern 1 :- 
		for(int r=1;r<=5;r++)
		{
			for(int c=1;c<=5;c++)
			{
				System.out.print("* ");
			}
			System.out.println(" ");
		}
		
		
		
		// Pattern 2 :- 
		for(int r=1;r<=5;r++)
		{
			for(int c=1;c<=r;c++)
			{
				System.out.print("*");
			}
			System.out.println(" ");
		}
		
		
		// Pattern 3:- 
		for(int r=1;r<=5;r++)
		{
			for(int c=4;c>=r;c--)
			{
				System.out.print("*");
			}
			System.out.println();
		}
		
		
		// Pattern 4 :- 
		for(int r=1;r<=5;r++)
		{
			for(int c=4;c>=r;c--)
			{
				System.out.print(" ");
			}
			for(int d=1;d<=r;d++)
			{
				System.out.print("*");
			}
			for(int e=2;e<=r;e++)
			{
				System.out.print("*");
			}
			System.out.println();
		}
		
		
		// Pattern 5 :- 
		char ch='A';
		for(int i=1;i<=5;i++)
		{
			for(int j=4;j>=i;j--)
			{
				System.out.print(" ");
			}
			for(int k=1;k<=i;k++)
			{
				System.out.print(ch);
				ch++;
			}
			for(int l=2;l<=i;l++)
			{
				System.out.print(ch);
				ch++;
			}
			System.out.println();
		}
		
		
		// Pattern 6 :-
		int num=1;
		for(int i=1;i<=3;i++)
		{
			for(int j=2;j>=i;j--)
			{
				System.out.print(" ");
			}
			for(int k=1;k<=i;k++)
			{
				System.out.print(num);
				num++;
			}
			for(int l=2;l<=i;l++)
			{
				System.out.print(num);
				num++;
			}
			System.out.println();
		}
	}

}
