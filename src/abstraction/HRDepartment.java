package abstraction;

public class HRDepartment extends Employee {

	public static void main(String[] args) 
	{
		HRDepartment h1=new HRDepartment();              // Child class reference and child class object
		h1.empId();
		h1.salary();
		h1.goodies();
		h1.work();
		h1.bonus();
		
		Employee e1=new HRDepartment();                  // Parent class reference and child class object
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
	public void salary()
	{
		System.out.println("Salary is 5 LPA");
	}
	

	
	
	
	

}
