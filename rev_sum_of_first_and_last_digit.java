public class rev_sum_of_first_and_last_digit
{
	public static void main(String ss[])
	{
		
		int n = 348917;
		int cpn = n;
		
		// 1 . cal last digit
		int ld = n % 10;
		
		//2 . cnt of no digits in n
		
		int cnt = 0;
		
		while(cpn > 0)
		{
			cpn = cpn / 10;
			cnt++;
		}
		
		
		// 3 . subtarct 1 form cnt to make it correct
		cnt = cnt - 1;
		
		
		//4 . cal first digit
		int fd = n / (int)(Math.pow(10 , cnt)) ;
		
		
		
		//5 . calculate sum
		
		int sum = fd + ld;
		
		System.out.println(sum);
		
		
		
		
		
	}
}