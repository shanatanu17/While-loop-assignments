public class rev_perfect_no
{
	public static void main(String ss[])
	{
		int n = 30;
		
		int i=1;
		int sum = 0;
		
		while(i < n)
		{
			if(n % i == 0)
			{
			  sum = sum + i;	
			}
			i++;
		}
		
		
		if(sum == n)
		{
			System.out.println(" Perfect no ");
		}
		else
		{
			System.out.println(" Not perfect no ");
		}
	}
}