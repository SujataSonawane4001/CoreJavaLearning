package encapsulation;

class EmployeeDetails {
	
	private int id;
	
	public void setID(int x)
	{
		id=x;
	}
	
	public int getID()
	{
	     return id;
	}
	
	
}

public class Company {

	public static void main(String[] args) 
	{
		EmployeeDetails e=new EmployeeDetails();
		e.setID(101);
		System.out.println("Id is :"+e.getID());
	}

}
