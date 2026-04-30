package constructor;

public class Parameterized {
	
	String name;
	int age;
	
	Parameterized(String name,int age)
	{
		this.name=name;
		this.age=age;
	}
	
	void print()
	{
		System.out.println("Name :"+name+" "+"Age :"+age);
	}

	public static void main(String[] args) 
	{
		Parameterized p1=new Parameterized("Abhi",20);
        p1.print();
	}

}
