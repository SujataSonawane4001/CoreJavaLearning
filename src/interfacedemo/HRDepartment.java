package interfacedemo;

public class HRDepartment implements Employee {

	public static void main(String[] args) 
	{
		HRDepartment h1=new HRDepartment();               // Child class reference and child class object
		h1.empId();
		h1.salary();
		h1.goodies();
		h1.work();
		h1.bonus();
		System.out.println("Value of X :"+HRDepartment.x);
		
		
		Employee e1=new HRDepartment();                   // Parent class reference and child class object
		e1.empId();
		e1.salary();
		e1.goodies();
		e1.work();
		
	}
	
	public void bonus()
	{
		System.out.println("Bonus is 15000 INR");
	}

	@Override
	public void empId() 
	{
		System.out.println("Employee Id :101");
	}

	@Override
	public void salary() 
	{
		System.out.println("Salary is 5LPA");
	}

	@Override
	public void goodies() 
	{
		System.out.println("Laptop, Identity Card, Water Bottle, Coffee Mug");
	}

	@Override
	public void work() 
	{
		System.out.println("Automation Testing");
	}

}
