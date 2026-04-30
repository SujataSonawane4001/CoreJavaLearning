package thiskeyword;

public class ThisDemo2 {
	
	ThisDemo2()
	{
		this("JDBC");
		System.out.println("Drivers are loading....");
	}
	
	ThisDemo2(String name)
	{
		this(50);
		System.out.println("Name of the driver :"+name);
	}
	
	ThisDemo2(int num)
	{
		System.out.println("Total number of the drivers :"+num);
	}
	
	void show()
	{
		System.out.println("This is the show method");
	}

	public static void main(String[] args) 
	{
		ThisDemo2 t1=new ThisDemo2();
		t1.show();
	}

}
