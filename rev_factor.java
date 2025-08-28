public class rev_factor
{
	public static void main(String ss[])
	{
		int n = 20;
		
		int i = 1;
		
		
		while(i <= n)
		{
			if(n % i == 0)
			{
				System.out.println(i);
			}
			i++;
		}
	}
}