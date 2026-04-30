package thiskeyword;

public class ThisDemo1 {
	
	public static void main(String[] args) 
	{
		ThisDemo1 t1=new ThisDemo1();
		t1.add(150);
	}
	
	void add(int sum)
	{
		this.add(50,50);
		System.out.println("Addition="+sum);
	}
	
	void add(int a,int b)
	{
		this.add(10, 20, 30);
		int c=a+b;
		System.out.println("Addition="+c);
	}
	
	void add(int a,int b,int c)
	{
		int d=a+b+c;
		System.out.println("Addition="+d);
	}
	
	// This keyword is used to invoke the current class methods
	
	

}
