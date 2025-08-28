public class check_prime
{
	public static void main(String ss[])
	{
		int n = 17;
		int i = 1;
		int cnt = 0;
		
		while(i <= n)
		{
			if(n  % i == 0)
			{
				cnt++;
			}
			i++;
		}
		
		if(cnt > 2)
		{
			System.out.println("prime no");
		}
		else
		{
			System.out.println("Not prime no ");
		}
	}
}