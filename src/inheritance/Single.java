package inheritance;


class Parent {
	
	int age=20;
	void add()
	{
		int a=25,b=30,c;
		c=a+b;
		System.out.println("Addition="+c);
	}
}


class Child extends Parent {
	
	public void substract()
	{
		int a=50,b=20,c;
		c=a-b;
		System.out.println("Substraction="+c);
	}
}


public class Single {

	public static void main(String[] args) 
	{
		Child c1=new Child();                         // Child class reference and child class object
		c1.add();
		c1.substract();
		
		
		Parent p1=new Parent();                       // Parent class reference and parent class object
		p1.add();
		
		Parent p2=new Child();                        // Parent class reference and child class object 
		p2.add();
		
	                                    
	}

}


    // Single Inheritance :- 
    /* i) In single inheritance only child and parent class will be there
     * ii)Child class will inherits the property of parent class by using extends keyword
     */
