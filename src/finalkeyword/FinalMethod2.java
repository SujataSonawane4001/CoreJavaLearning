package finalkeyword;

public class FinalMethod2 extends FinalMethod1 {

	public static void main(String[] args) 
	{
		FinalMethod2 f2=new FinalMethod2();
		f2.show();
		f2.add(20, 40);
	}

	public void show()
	{
		System.out.println("This is show method of FinalMethod1 Class");
	}
	
	public void add(int a,int b)
	{
		int c=a+b;
		System.out.println("Addition="+c);
	}

}
