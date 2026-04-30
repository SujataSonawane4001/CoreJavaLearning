package superkeyword;

public class Child extends Parent{
	
	int age=10;
	String name;
	Child()
	{
		System.out.println("This is child class constructor");
	}
	
	Child(String name)
	{
		super("Java");
		this.name=name;
		System.out.println("Programming knowledge Name in child class:"+name);
	}

	public static void main(String[] args) 
	{
		Child c1=new Child("Python");
		c1.showAge();
        c1.substract(50, 30);
	}
	
	public void showAge()
	{
		System.out.println("Age :"+super.age);
	}
	
	public void substract(int a,int b)
	{
		super.add(50, 50);
		int c=a-b;
		System.out.println("Substraction="+c);
	}
}


    // Super Keyword :- 
    /* i) When child class inherits the parent class then by using Super keyword the variables and methods
     *    of parent class can be accessed in immediate parent class
     * ii) Basically the super keyword is used to represent the variables and methods of parent class
     * iii) When child class inherits the parent class the no argument constructor of parent class gets
     *      invoked automatically at the time of object creation of child class and same thing happens in 
     *      the case of parameterized constructor also
     */
