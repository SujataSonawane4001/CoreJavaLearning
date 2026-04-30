package array;

public class TwoDimArray {

	public static void main(String[] args) 
	{
		// 1) int array (2x2)
		int[][] num= new int[2][2];
		num[0][0]=10;
		num[0][1]=20;
		num[1][0]=30;
		num[1][1]=40;
		for(int r=0;r<2;r++)
		{
			for(int c=0;c<2;c++)
			{
				System.out.println("Number form array :"+num[r][c]);
			}
		}
		
		
		// 2) String array (2x3)
		String[][] laptop=new String[2][3];
		laptop[0][0]="Dell";
		laptop[0][1]="Lenovo";
		laptop[0][2]="Samsung";
		laptop[1][0]="Apple";
		laptop[1][1]="HP";
		laptop[1][2]="Asus";
		for(int r=0;r<2;r++)
		{
			for(int c=0;c<3;c++)
			{
				System.out.println("Laptop :"+laptop[r][c]);
			}
		}
		
		
		// 3) String array (3x2)
		String[][] language=new String[3][2];
		language[0][0]="Java";
		language[0][1]="Python";
		language[1][0]="C#";
		language[1][1]="HTML";
		language[2][0]="Java Script";
		language[2][1]="CSS";
		for(int r=0;r<3;r++)
		{
			for(int c=0;c<2;c++)
			{
				System.out.println("Language :"+language[r][c]);
			}
		}

	}

}
