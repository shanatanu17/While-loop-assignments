public class rev_strong_number
{
	public static void main(String ss[])
	{
		int n = ;
		int cpn = n;
		int ld;
		
		int sum = 0;
		
		
		while(cpn > 0)
		{
			ld = cpn % 10;
			
			int fact = 1;
			while(ld > 0)
			{
				fact = fact * ld;
				ld--;
			}
			
			sum = sum + fact;
			
			cpn = cpn / 10;
			
		}
		
		
		if(n == sum)
		{
			System.out.println(" Strong no ");
		}
		else
		{
			System.out.println("Not strong no");
		}
	}
}