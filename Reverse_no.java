public class Reverse_no
{
	public static void main(String ss[])
	{
		int n = 1570893;
		
		int cpn = n;
		
		int rev = 0;
		int ld;
		
		
		while(cpn > 0)
		{
			ld = cpn % 10;
			rev = rev * 10 + ld;
			cpn = cpn / 10;
		}
		
		
		System.out.println("Rervser of a no is " + rev);
	}
}