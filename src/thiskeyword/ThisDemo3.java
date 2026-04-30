package thiskeyword;

public class ThisDemo3 {
	
	String name;
	int id;
	
	ThisDemo3(String name,int age)
	{
		this.name=name;
		this.id=age;
	}
	
	void show()
	{
		System.out.println("Name :"+name+"  "+"Id :"+id);
	}

	public static void main(String[] args) 
	{
		ThisDemo3 t1=new ThisDemo3("Sanket",101);
		t1.show();
	}
	
	
	// This keyword is used to represent immediate current class variable.
	
}
