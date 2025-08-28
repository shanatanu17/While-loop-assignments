public class Armstrong_no
{
	public static void main(String ss[])
	{
		int n = 153;
		
		int cpn = n;
		int cpn2 = n;
		int ld;
		int sum = 0;
		int val;
		
		
		
		//1.count
		int cnt = 0;
		
		while(cpn  > 0)
		{
			cpn = cpn / 10;
			cnt++;
		}
		
		
		// 2. logic 
		
		while(cpn2 > 0)
		{
		 ld = cpn2 % 10;
		 val = (int)(Math.pow(ld,cnt));
	     sum = sum + val;
		 
		 cpn2 = cpn2 / 10;
		}
		
		System.out.println("sum  is " + sum);
		
		if(sum == n)
		{
			System.out.println("Armstrong_no");
		}
		else
		{
			System.out.println("Not Armstrong_no");
		}
		
		
		
		
	}
}