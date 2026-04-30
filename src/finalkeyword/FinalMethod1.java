package finalkeyword;

public class FinalMethod1 {
	
	
	public void show()
	{
		System.out.println("This is show method of FinalMethod1 Class");
	}
	
	public void add(int a,int b)
	{
		int c=a+b;
		System.out.println("Addition="+c);
	}

	
	// When a method is declared as final then that method can't get override
	// When any class is declared as final then that class can't get inherited
}
