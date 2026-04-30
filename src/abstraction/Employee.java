package abstraction;

public abstract class Employee {
	
	
	public void empId()
	{
		System.out.println("Employee Id :101");
	}
	
	public abstract void salary();
	
	public void goodies()
	{
		System.out.println("Laptop, Identity Card, Water Bottle, Coffee Mug");
	}
	
	public void work()
	{
		System.out.println("Automation Testing");
	}
	

}


    // Abstraction :- 
    /* i) Abstraction means hiding details and showing only essential information to user
     * ii)Abstraction can be achieved by using abstract class and by using interface
     * iii) In abstract class if single method is found abstract then such class needs to be define as an
     *      abstract class
     * iv) We can not create an object of abstract class
     * v) Abstract method basically means such method which does not have body
     * vi) Child class must implements all abstract methods of abstract class
     * vii) If a class contains all concrete methods then also we can mark that class as an abstract
     */
