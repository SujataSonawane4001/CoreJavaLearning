package interfacedemo;

public interface Employee {
	
    int x=100;
	
	public void empId();
	public void salary();
	public void goodies();
	public void work();
	
}


   // Interface :- 
   /* i) It is a block of code by which we can achieve 100% abstraction in java. (As per the definition) but
    *    after the java 8 version even in an interface we can declare the concrete method.
    * ii) by using an abstract class we can achieve the partail abstraction i,e (0 to 100%) while by using
    *     interface we can achieve the full abstraction i,e 100%
    * iii) By default all the methods inside the interface are abstract methods. (Abstract Methods :- The methods
    *      which does not have body such methods are called as an abstract methods)
    * iv) As all the methods inside the interface are abstract that's why we can not create the object of Interface
    * v)  By default all the methods inside the interface are public and abstract
    * vii) While all the variable inside an interface are public, static and final
    */      
