public class find_sum
{
	public static void main(String ss[])
	{
		int n = 100;
		int sum = 0;
		int i=1;
		
		
		while(i <= n)
		{
			if(i % 2 != 0)
			{
				sum = sum + i;
			}
			i++;
			
		}
		
		System.out.println(sum);
	}
}