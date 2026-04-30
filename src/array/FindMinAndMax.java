package array;

public class FindMinAndMax {
	
	   // Program 4 : Find max and minimum array element
    public static void main(String[] args) 
	{
	    int[] arr= {50,10,30,40,20};
	    int min=arr[2],max=arr[3];
	    
	    for(int i=0;i<=arr.length-1;i++)
	    {
	    	if(arr[i]<min)
	    	{
	    		min=arr[i];
	    	}
	    }
        System.out.println("Minimum Value :"+min);
        
        for(int i=0;i<=arr.length-1;i++)
        {
        	if(arr[i]>max)
        	{
        		max=arr[i];
        	}
        }
        System.out.println("Maximum Value :"+max);
	}

}
