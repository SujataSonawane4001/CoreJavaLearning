package classobjectandmethod;

        // Object initialization by methods

public class Initialization2 {
	
	String name;
	int id;
	
	void display(String n,int i)
	{
		name=n;
		id=i;
		System.out.println("Name :"+name+" "+"Id :"+id);
	}
	


	public static void main(String[] args) 
	{
		Initialization2 i2=new Initialization2();
		i2.display("Connor", 102);
	}

	
}
