public class rev_swap_first_and_last
{
	public static void main(String ss[])
	{
		
		int n = 22423449;
		int cpn = n;
		
		// 1 . cal last digit
		int last = n % 10;
		
		//2 . cnt of no digits in n
		
		int cnt = 0;
		
		while(cpn > 0)
		{
			cpn = cpn / 10;
			cnt++;
		}
		
		
		// 3 . subtarct 1 form cnt to make it correct
		cnt = cnt - 1;
		
		int p = (int)(Math.pow(10 , cnt));
		
		
		//4 . cal first digit
		int first = n / p;
		


        //5.  now , logic to make a 'n' as in correct form.
		
		n = n % p;
		
		n = n / 10;
		
		last = last * p;
		
		n = n * 10;
		
		
		int swapno = last + n + first;
		
		System.out.println(swapno);
		 
		 
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
       

		
		
		
		
		
	}
}